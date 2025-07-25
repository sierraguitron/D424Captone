package com.sev1.gerri.services;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sev1.gerri.dao.DetailsRepository;
import com.sev1.gerri.dao.GroupsRepository;
import com.sev1.gerri.dao.LocationsRepository;
import com.sev1.gerri.entities.AssetDetail;
import com.sev1.gerri.entities.AssetGroup;
import com.sev1.gerri.entities.AssetLocation;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.sev1.gerri.dao.AssetsRepository;
import com.sev1.gerri.dto.AssetsDTO;
import com.sev1.gerri.entities.Asset;

import jakarta.transaction.Transactional;

@Service
public class AssetsService {

    private final AssetsRepository assetsRepository;
    private final GroupsRepository groupsRepository;
    private final DetailsRepository detailsRepository;
    private final LocationsRepository locationsRepository;


    //initializes instances of repositories
    public AssetsService (AssetsRepository assetsRepository,
                          GroupsRepository groupsRepository,
                          DetailsRepository detailsRepository,
                          LocationsRepository locationsRepository) {
        this.assetsRepository = assetsRepository;
        this.groupsRepository = groupsRepository;
        this.detailsRepository = detailsRepository;
        this.locationsRepository = locationsRepository;
    }

    //pull all in as DTO
    public List<AssetsDTO> findAllAssets() {
        return assetsRepository.findAll().stream()
        .map(asset -> new AssetsDTO(
            asset.getAssetId(),
            asset.getAssetName(),
            asset.getSerialNumber(),
            asset.getDetail().getFunction(),
            asset.getDetail().getComponentId(),
            asset.getGroup().getSiteName()
            ))
            .collect(Collectors.toList());
    }
    
    //pull by ID for updates/deletes
    public Optional<Asset> findByAssetId(String assetId) {
        return assetsRepository.findByAssetId(assetId);
    }

    public List<AssetsDTO> findAssetsDTOsByIds(List <String> ids) {
        return assetsRepository.findAllById(ids)
                .stream()
                .map(this::toDTO)
                .toList(); }

    public List<AssetsDTO> searchByField(String field, String value) {
        return switch (field) {
            case "assetId" -> assetsRepository
                    .findByAssetIdContainingIgnoreCase(value)
                    .stream().map(this::toDTO).toList();

            case "assetName" -> assetsRepository
                    .findByAssetNameContainingIgnoringCase(value)
                    .stream().map(this::toDTO).toList();

            case "serialNumber" -> assetsRepository
                    .findBySerialNumberContainingIgnoreCase(value)
                    .stream().map(this::toDTO).toList();

            case "function" -> assetsRepository
                    .findByDetail_FunctionContainingIgnoreCase(value)
                    .stream().map(this::toDTO).toList();

            case "componentId" -> assetsRepository
                    .findByDetail_ComponentIdContainingIgnoreCase(value)
                    .stream().map(this::toDTO).toList();

            case "siteName" -> assetsRepository
                    .findByGroup_SiteNameContainingIgnoreCase(value)
                    .stream().map(this::toDTO).toList();
            default -> throw new IllegalArgumentException("Invalid field: " + field);
        };
    }

    //save function
    @Transactional
    public Asset createOrUpdateAsset(Asset payload) {
        AssetLocation locationDto = payload.getLocation();
        AssetDetail detailDto = payload.getDetail();
        AssetGroup groupDto = payload.getGroup();

        AssetLocation location = locationsRepository.findByRackAndRackUAndRackFaceAndRackUSlotAndFlipped(
                locationDto.getRack(), locationDto.getRackU(), locationDto.getRackFace(), locationDto.getRackUSlot(), locationDto.isFlipped())
                .orElseGet(()-> locationsRepository.save(new AssetLocation(locationDto)));

        AssetDetail detail = detailsRepository.findByFunctionAndPurposeAndMbsePartAndComponentId(
                detailDto.getFunction(), detailDto.getPurpose(), detailDto.getMbsePart(), detailDto.getComponentId())
                .orElseGet(()-> detailsRepository.save(new AssetDetail(detailDto)));

        AssetGroup group = groupsRepository.findBySiteNameAndStateAndPhase(
                groupDto.getSiteName(), groupDto.getState(), groupDto.getPhase())
                .orElseGet(()-> groupsRepository.save(new AssetGroup(groupDto)));

        Asset asset = new Asset(payload);
        asset.setLocation(location);
        asset.setDetail(detail);
        asset.setGroup(group);

        try {
            return assetsRepository.save(asset);
        } catch (Exception ex) {
            System.err.println("Error during creation: " + ex.getMessage());
            throw new RuntimeException("Asset creation failed..");
        }
    }

    @Transactional  //old, new above
    public Asset saveAsset(Asset asset) {
        AssetDetail detail = asset.getDetail();
        AssetGroup group = asset.getGroup();
        AssetLocation location = asset.getLocation();

        detailsRepository.save(detail);
        locationsRepository.save(location);
        groupsRepository.save(group);

        return assetsRepository.save(asset);
    }

    //update function
    @Transactional
    public Asset updateAsset(String assetId, Asset updatedAsset) { 
        Asset asset = findByAssetId(assetId).orElseThrow(()-> new RuntimeException("Asset not found"));
        BeanUtils.copyProperties(updatedAsset, asset, "id");
        return assetsRepository.save(asset); }

    //delete function
    @Transactional
    public void deleteAsset(String assetId) { 
        if (assetsRepository.existsById(assetId)) { 
            assetsRepository.deleteById(assetId);
        } else { 
            throw new RuntimeException("Asset not found");
        } }


    public byte[] generateCsv(List<AssetsDTO> dtos) {
        var sb = new StringBuilder();
        LocalDateTime now = LocalDateTime.now();
        sb.append("Date of report: ").append(now).append("\n");
        sb.append("Asset ID, Asset Name, Serial Number, Detail Function, Detail Component Id, Site Name\n");
        for (var d : dtos) {
            sb.append(String.format("%s, %s, %s, %s, %s, %s\n",
                    escape(d.getAssetId()),
                    escape(d.getAssetName()),
                    escape(d.getSerialNumber()),
                    escape(d.getFunction()),
                    escape(d.getComponentId()),
                    escape(d.getSiteName())));
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String escape(String s) {
        if (s == null) return "";
        return "\"" + s.replace("\"", "\"\"") + "\"";
    }

    private AssetsDTO toDTO(Asset asset) {
    return new AssetsDTO(
            asset.getAssetId(),
            asset.getAssetName(),
            asset.getSerialNumber(),
            asset.getDetail().getFunction(),
            asset.getDetail().getComponentId(),
            asset.getGroup().getSiteName());
    }
}

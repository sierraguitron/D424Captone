package com.sev1.gerri.service;

import com.sev1.gerri.dao.AssetsRepository;
import com.sev1.gerri.dao.DetailsRepository;
import com.sev1.gerri.dao.GroupsRepository;
import com.sev1.gerri.dao.LocationsRepository;
import com.sev1.gerri.entities.Asset;
import com.sev1.gerri.entities.AssetDetail;
import com.sev1.gerri.entities.AssetGroup;
import com.sev1.gerri.entities.AssetLocation;
import com.sev1.gerri.mocks.AssetBuilder;
import com.sev1.gerri.mocks.AssetDetailBuilder;
import com.sev1.gerri.mocks.AssetGroupBuilder;
import com.sev1.gerri.mocks.AssetLocationBuilder;
import com.sev1.gerri.services.AssetsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateOrUpdateTest {

    @Mock
    private AssetsRepository assetsRepository;

    @Mock
    private GroupsRepository groupsRepository;

    @Mock
    private DetailsRepository detailsRepository;

    @Mock
    private LocationsRepository locationsRepository;

    @InjectMocks
    private AssetsService assetsService;

    @Test //create or update asset - find match in repository
    public void testCreateOrUpdateAsset_findBranch() throws Exception {
        //Builds each dto object
        AssetLocation locationDto = AssetLocationBuilder.build(0);
        AssetDetail detailDto = AssetDetailBuilder.build(0);
        AssetGroup groupDto = AssetGroupBuilder.build(0);

        //simulates finding object in repository
        AssetLocation inRepoLocation = new AssetLocation(locationDto);
        inRepoLocation.setLocationID(11L);

        AssetDetail inRepoDetail = new AssetDetail(detailDto);
        inRepoDetail.setDetailID(12L);

        AssetGroup inRepoGroup = new AssetGroup(groupDto);
        inRepoGroup.setGroupID(13L);

        //maps repo function for mockito
        when(locationsRepository.findByRackAndRackUAndRackFaceAndRackUSlotAndFlipped(
                locationDto.getRack(), locationDto.getRackU(), locationDto.getRackFace(),
                locationDto.getRackUSlot(), locationDto.isFlipped()))
                .thenReturn(Optional.of(inRepoLocation));
        when(detailsRepository.findByFunctionAndPurposeAndMbsePartAndComponentId(
                detailDto.getFunction(), detailDto.getPurpose(), detailDto.getMbsePart(), detailDto.getComponentId()))
                .thenReturn(Optional.of(inRepoDetail));
        when(groupsRepository.findBySiteNameAndStateAndPhase(
                groupDto.getSiteName(), groupDto.getState(), groupDto.getPhase()))
                .thenReturn(Optional.of(inRepoGroup));

        Asset assetDto = AssetBuilder.build(1);
        assetDto.setLocation(inRepoLocation);
        assetDto.setDetail(inRepoDetail);
        assetDto.setGroup(inRepoGroup);

        when(assetsRepository.save(any(Asset.class))).thenReturn(assetDto);

        Asset result = assetsService.createOrUpdateAsset(assetDto);

        assertNotNull(result);
        assertEquals(assetDto.getAssetId(), result.getAssetId());
        assertEquals(inRepoLocation.getLocationID(), result.getLocation().getLocationID());
        assertEquals(inRepoDetail.getDetailID(), result.getDetail().getDetailID());
        assertEquals(inRepoGroup.getGroupID(), result.getGroup().getGroupID());

    }

    @Test
    public void testCreateOrUpdateAsset_newSaveBranch() throws Exception {
        AssetLocation locationDto = AssetLocationBuilder.build(1);
        AssetDetail detailDto = AssetDetailBuilder.build(1);
        AssetGroup groupDto = AssetGroupBuilder.build(1);

        AssetLocation newLocation = new AssetLocation(locationDto);
        newLocation.setLocationID(100L);

        AssetDetail newDetail = new AssetDetail(detailDto);
        newDetail.setDetailID(102L);

        AssetGroup newGroup = new AssetGroup(groupDto);
        newGroup.setGroupID(104L);

        when(locationsRepository.findByRackAndRackUAndRackFaceAndRackUSlotAndFlipped(
                locationDto.getRack(), locationDto.getRackU(), locationDto.getRackFace(),
                locationDto.getRackUSlot(), locationDto.isFlipped()))
                .thenReturn(Optional.empty());
        when(locationsRepository.save(any(AssetLocation.class))).thenReturn(newLocation);

        when(detailsRepository.findByFunctionAndPurposeAndMbsePartAndComponentId(
                detailDto.getFunction(), detailDto.getPurpose(), detailDto.getMbsePart(), detailDto.getComponentId()))
                .thenReturn(Optional.empty());
        when(detailsRepository.save(any(AssetDetail.class))).thenReturn(newDetail);

        when(groupsRepository.findBySiteNameAndStateAndPhase(
                groupDto.getSiteName(), groupDto.getState(), groupDto.getPhase()))
                .thenReturn(Optional.empty());
        when(groupsRepository.save(any(AssetGroup.class))).thenReturn(newGroup);

        Asset assetDto = AssetBuilder.build(2);
        assetDto.setLocation(newLocation);
        assetDto.setDetail(newDetail);
        assetDto.setGroup(newGroup);

        when(assetsRepository.save(any(Asset.class))).thenReturn(assetDto);

        Asset result = assetsService.createOrUpdateAsset(assetDto);

        assertNotNull(result);
        assertEquals(assetDto.getAssetId(), result.getAssetId());
        assertEquals(newLocation.getLocationID(), result.getLocation().getLocationID());
        assertEquals(newDetail.getDetailID(), result.getDetail().getDetailID());
        assertEquals(newGroup.getGroupID(), result.getGroup().getGroupID());
    }
}

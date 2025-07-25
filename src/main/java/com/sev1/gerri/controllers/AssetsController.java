package com.sev1.gerri.controllers;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import com.sev1.gerri.dto.AssetsDTO;
import com.sev1.gerri.entities.Asset;
import com.sev1.gerri.services.AssetsService;

@RestController
@RequestMapping("/api/assets")
public class AssetsController {

    @Autowired
    private AssetsService assetsService;

    //grabs assets formatted as DTO
    @GetMapping("/all")
    public List<AssetsDTO> getAllEntries() {
        return assetsService.findAllAssets();
    }

    @GetMapping("/findByAssetId")
    public ResponseEntity<Optional<Asset>> findByAssetId(@RequestParam String assetId) {
        Optional<Asset> assets = assetsService.findByAssetId(assetId);
        return ResponseEntity.ok(assets); }

    @PostMapping("/export")
    public ResponseEntity<byte[]> exportAssets(@RequestParam List<String> assetIds) {
        List<AssetsDTO> dtos = assetsService.findAssetsDTOsByIds(assetIds);

        byte[] csv = assetsService.generateCsv(dtos);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename = selected_assets.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(csv);
    }

    @GetMapping("/search")
    public ResponseEntity<List<AssetsDTO>> searchAssets(
            @RequestParam(name="field", required = true) String field,
            @RequestParam(name = "value", required = true) String value) {
        List<AssetsDTO> results = assetsService.searchByField(field, value);
        return ResponseEntity.ok(results);
    }

    /*@PostMapping("/checkCreate")
    public ResponseEntity<Map<String, Object>> prepAsset(@RequestBody Asset payload) {
        Long groupId = assetsService.checkGroup(payload.getGroup());
        Long detailId = assetsService.checkDetail(payload.getDetail());
        Long locationId = assetsService.checkLocation(payload.getLocation());

        if (groupId == null || detailId == null || locationId == null) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to resolve or create one or more entities"));
        }

        Map<String, Object> ids = new HashMap<>();
        ids.put("groupId", groupId);
        ids.put("detailId", detailId);
        ids.put("locationId", locationId);

        return ResponseEntity.ok(ids);
    }*/

    @PostMapping
    public ResponseEntity<Asset> createAsset(@Valid @RequestBody Asset asset) {
        System.out.println(asset);
        Asset savedAsset = assetsService.createOrUpdateAsset(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAsset);
    }

    @PutMapping
    public ResponseEntity<Asset> updateAsset(@RequestParam String assetId, @RequestBody Asset updatedAsset) { 
        Optional<Asset> asset = assetsService.findByAssetId(assetId);
        if (asset.isPresent()) {
            Asset savedAsset = assetsService.updateAsset(assetId, updatedAsset);
            return ResponseEntity.ok(savedAsset);
        } else { 
            return ResponseEntity.status(HttpStatus.NOT_FOUND) .body(null);
        }
    }
    @DeleteMapping
    public ResponseEntity<String> deleteAsset(@RequestParam String assetId) { 
        try{ 
            assetsService.deleteAsset(assetId);
            return ResponseEntity.ok("Asset with ID " + assetId + " has been deleted.");
        } catch (Exception e) { 
            return ResponseEntity.status(HttpStatus.NOT_FOUND) .body("Asset with ID " + assetId + " not found.");
        }
    }
}

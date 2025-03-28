package com.sev1.gerri.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sev1.gerri.enitities.Asset;
import com.sev1.gerri.services.AssetsService;

@RestController
@RequestMapping("/api/assets")
public class AssetsController {

    private final AssetsService assetsService;

    public AssetsController(AssetsService assetsService) { 
        this.assetsService = assetsService;
    }


    @GetMapping("/all")
    public List<Asset> getAllEntries() {
        return assetsService.findAllAssets();
    }

    @GetMapping("/findByAssetId")
    public ResponseEntity<Optional<Asset>> findByAssetId(@RequestParam String assetId) { 
        Optional<Asset> assets = assetsService.findByAssetId(assetId);
        return ResponseEntity.ok(assets);
    }

    @GetMapping("/findBySiteName")
    public ResponseEntity<List<Asset>> findBySiteName(@RequestParam String siteName) {
        List<Asset> assets = assetsService.findBySiteName(siteName);
        return ResponseEntity.ok(assets);
    }

    @PostMapping("/api/assets")
    public ResponseEntity<Asset> createAsset(@RequestBody Asset asset) {
        Asset savedAsset = assetsService.saveAsset(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAsset);
    }

    @PutMapping("/api/assets")
    public ResponseEntity<Asset> updateAsset(@RequestParam String assetId, @RequestBody Asset updatedAsset) { 
        Optional<Asset> asset = assetsService.findByAssetId(assetId);
        if (asset.isPresent()) {
            Asset savedAsset = assetsService.updateAsset(assetId, updatedAsset);
            return ResponseEntity.ok(savedAsset);
        } else { 
            return ResponseEntity.status(HttpStatus.NOT_FOUND) .body(null);
        }
    }
    @DeleteMapping("/api/assets")
    public ResponseEntity<String> deleteAsset(@RequestParam String assetId) { 
        try{ 
            assetsService.deleteAsset(assetId);
            return ResponseEntity.ok("Asset with ID " + assetId + " has been deleted.");
        } catch (Exception e) { 
            return ResponseEntity.status(HttpStatus.NOT_FOUND) .body("Asset with ID " + assetId + " not found.");
        }
    }
}

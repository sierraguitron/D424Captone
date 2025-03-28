package com.sev1.gerri.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.sev1.gerri.dao.AssetsRepository;
import com.sev1.gerri.enitities.Asset;

import jakarta.transaction.Transactional;

@Service
public class AssetsService {

    private final AssetsRepository assetsRepository;

    public AssetsService(AssetsRepository assetsRepository) { 
        this.assetsRepository = assetsRepository;
    }

    public List<Asset> findAllAssets() {
        return assetsRepository.findAll();
    }
    
    public Optional<Asset> findByAssetId(String assetId) {
        return assetsRepository.findByAssetId(assetId);
    }
    
    public List<Asset> findBySiteName(String siteName) {
        return assetsRepository.findBySiteNameContaining(siteName);
    }

    public Asset saveAsset(Asset asset) { 
        return assetsRepository.save(asset);
    }

    @Transactional
    public Asset updateAsset(String assetId, Asset updatedAsset) { 
        Asset asset = findByAssetId(assetId).orElseThrow(()-> new RuntimeException("Asset not found"));
        BeanUtils.copyProperties(updatedAsset, asset, "id");
        return assetsRepository.save(asset);
    }

    @Transactional
    public void deleteAsset(String assetId) { 
        if (assetsRepository.existsById(assetId)) { 
            assetsRepository.deleteById(assetId);
        } else { 
            throw new RuntimeException("Asset not found");
        };
    }
}

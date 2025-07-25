package com.sev1.gerri.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sev1.gerri.entities.Asset;

@Repository
public interface AssetsRepository extends JpaRepository<Asset, String> {

    Optional<Asset> findByAssetId(String assetId);

    List<Asset> findByAssetIdContainingIgnoreCase(String assetId);
    List<Asset> findByAssetNameContainingIgnoringCase(String assetName);
    List<Asset> findBySerialNumberContainingIgnoreCase(String serialNumber);
    List<Asset> findByDetail_FunctionContainingIgnoreCase(String detail);
    List<Asset> findByDetail_ComponentIdContainingIgnoreCase(String componentId);
    List<Asset> findByGroup_SiteNameContainingIgnoreCase(String siteName);
    
}

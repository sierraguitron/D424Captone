package com.sev1.gerri.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sev1.gerri.enitities.Asset;

@Repository
public interface AssetsRepository extends JpaRepository<Asset, String> {

    Optional<Asset> findByAssetId(String assetId);
    List<Asset> findBySiteNameContaining(String siteName);
    
}

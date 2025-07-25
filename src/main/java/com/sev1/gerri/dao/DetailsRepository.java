package com.sev1.gerri.dao;

import com.sev1.gerri.entities.AssetDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DetailsRepository extends JpaRepository<AssetDetail, Long> {
    Optional<AssetDetail> findByFunctionAndPurposeAndMbsePartAndComponentId(String function, String purpose, String mbsePart, String componentId);
}

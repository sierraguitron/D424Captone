package com.sev1.gerri.dao;

import com.sev1.gerri.entities.AssetLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LocationsRepository extends JpaRepository<AssetLocation, Long> {
    Optional<AssetLocation> findByRackAndRackUAndRackFaceAndRackUSlotAndFlipped(String rack, int rackU, String rackFace, String rackUSlot, boolean flipped);
}

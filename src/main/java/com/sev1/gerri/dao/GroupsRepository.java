package com.sev1.gerri.dao;

import com.sev1.gerri.entities.AssetGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface GroupsRepository extends JpaRepository<AssetGroup, Long> {

    Optional<AssetGroup> findBySiteNameAndStateAndPhase(String siteName, String state, String phase);
}

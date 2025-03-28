package com.sev1.gerri.enitities;

import jakarta.persistence.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="ASSETS")
public class Asset {
    
    @Id
    @Column(name = "AssetID")
    @NonNull
    private String assetId;

    @Column(name = "AssetName")
    private String assetName;

    @Column(name = "Rack")
    private String rack;

    @Column(name = "RackU")
    private int rackU;

    @Column(name = "SerialNumber")
    private String serialNumber;

    @Column(name = "Phase")
    private String phase;

    @Column(name = "RackFace")
    private String rackFace;

    @Column(name = "RackUSlot")
    private String rackUSlot;

    @Column(name = "Flipped")
    private boolean flipped;

    @Column(name = "Comments")
    private String comments;

    @Column(name = "Function")
    private String function;

    @Column(name = "Purpose")
    private String purpose;

    @Column(name = "MbsePart")
    private String mbsePart;

    @Column(name = "ComponentID")
    private String componentID;

    @Column(name = "SiteName")
    @NonNull
    private String siteName;

    @Column(name = "State")
    private String state;

    /*keeps track of updates, need to add this column first in postgres
    @Version
    private Long version;
    */
}

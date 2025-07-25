package com.sev1.gerri.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="ASSETS")
public class Asset {
    
    @Id
    @Column(name = "AssetID")
    @NotNull
    private String assetId;

    @Column(name = "AssetName")
    private String assetName;

    @Column(name = "SerialNumber")
    private String serialNumber;

    @Column(name = "Comments")
    private String comments;


    @ManyToOne @JoinColumn(name = "group_id")
    private AssetGroup group;

    @ManyToOne @JoinColumn(name = "detail_id")
    private AssetDetail detail;

    @ManyToOne @JoinColumn(name = "location_id")
    private AssetLocation location;

    public Asset(Asset other) {
        this.assetId = other.assetId;
        this.assetName = other.assetName;
        this.serialNumber = other.serialNumber;
        this.comments = other.comments;
        this.group = other.group;
        this.detail = other.detail;
        this.location = other.location;
    }


    public @NotNull String getAssetId() {
        return assetId;
    }

    public void setAssetId(@NotNull String assetId) {
        this.assetId = assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public AssetGroup getGroup() { return group; }

    public void setGroup(AssetGroup group) {
        this.group = group;
    }

    public AssetDetail getDetail() {
        return detail;
    }

    public void setDetail(AssetDetail detail) {
        this.detail = detail;
    }

    public AssetLocation getLocation() {
        return location;
    }

    public void setLocation(AssetLocation location) {
        this.location = location;
    }

    public Asset(String assetId, String assetName, String serialNumber, String comments, AssetGroup group, AssetDetail detail, AssetLocation location) {
        this.assetId = assetId;
        this.assetName = assetName;
        this.serialNumber = serialNumber;
        this.comments = comments;
        this.group = group;
        this.detail = detail;
        this.location = location;
    }
    public Asset() {}
}


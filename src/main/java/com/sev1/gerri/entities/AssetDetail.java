package com.sev1.gerri.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
@Table(name = "ASSET_DETAILS")
public class AssetDetail {

    @Id
    @Column(name = "DetailID")
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long detailID;

    @Column(name = "Function")
    private String function;

    @Column(name = "Purpose")
    private String purpose;

    @Column(name = "MbsePart")
    private String mbsePart;

    @Column(name = "ComponentID")
    private String componentId;

    @OneToMany(mappedBy = "detail")
    @JsonIgnore
    private List<Asset> assets;

    public AssetDetail(AssetDetail otherDetail) {
        this.function = otherDetail.function;
        this.purpose = otherDetail.purpose;
        this.mbsePart = otherDetail.mbsePart;
        this.componentId = otherDetail.componentId;
    }

    @NotNull
    public Long getDetailID() {
        return detailID;
    }

    public void setDetailID(@NotNull Long detailID) {
        this.detailID = detailID;
    }

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getMbsePart() {
        return mbsePart;
    }

    public void setMbsePart(String mbsePart) {
        this.mbsePart = mbsePart;
    }

    public String getComponentId() {
        return componentId;
    }

    public void setComponentId(String componentId) {
        this.componentId = componentId;
    }

    public AssetDetail(String function, String purpose, String mbsePart, String componentId) {
        this.function = function;
        this.purpose = purpose;
        this.mbsePart = mbsePart;
        this.componentId = componentId;
    }
    public AssetDetail() {}

    public static AssetDetail of(String function, String purpose, String mbsePart, String componentId) {
        AssetDetail assetDetail = new AssetDetail();
        assetDetail.setFunction(function);
        assetDetail.setPurpose(purpose);
        assetDetail.setMbsePart(mbsePart);
        assetDetail.setComponentId(componentId);
        return assetDetail;
    }
}

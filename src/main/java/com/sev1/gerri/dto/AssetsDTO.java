package com.sev1.gerri.dto;

import lombok.Getter;
import lombok.Setter;

public class AssetsDTO {
    private String assetId;
    private String assetName;
    private String serialNumber;
    private String function;
    private String componentId;
    private String siteName;


    public AssetsDTO(String assetId, String assetName, String serialNumber, String function, String componentId, String siteName) {
        this.assetId = assetId;
        this.assetName = assetName;
        this.serialNumber = serialNumber;
        this.function = function;
        this.componentId = componentId;
        this.siteName = siteName;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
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

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public String getComponentId() {
        return componentId;
    }

    public void setComponentId(String componentId) {
        this.componentId = componentId;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }
}

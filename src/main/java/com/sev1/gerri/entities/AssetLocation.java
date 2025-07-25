package com.sev1.gerri.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;


@Entity
@Table(name = "ASSET_LOCATION")
public class AssetLocation {

    @Id
    @Column(name = "LocationID")
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long locationID;

    @Column(name = "Rack")
    private String rack;

    @Column(name = "RackU")
    private int rackU;

    @Column(name = "RackFace")
    private String rackFace;

    @Column(name = "RackUSlot")
    private String rackUSlot;

    @Column(name = "Flipped")
    private boolean flipped;

    @OneToMany(mappedBy = "location")
    @JsonIgnore
    private List<Asset> assets;

    public AssetLocation(AssetLocation otherLocation) {
        this.rack = otherLocation.rack;
        this.rackU = otherLocation.rackU;
        this.rackFace = otherLocation.rackFace;
        this.rackUSlot = otherLocation.rackUSlot;
        this.flipped = otherLocation.flipped;
    }

    @NotNull
    public Long getLocationID() {
        return locationID;
    }

    public void setLocationID(@NotNull Long locationID) {
        this.locationID = locationID;
    }

    public String getRack() {
        return rack;
    }

    public void setRack(String rack) {
        this.rack = rack;
    }

    public int getRackU() {
        return rackU;
    }

    public void setRackU(int rackU) {
        this.rackU = rackU;
    }

    public String getRackFace() {
        return rackFace;
    }

    public void setRackFace(String rackFace) {
        this.rackFace = rackFace;
    }

    public String getRackUSlot() {
        return rackUSlot;
    }

    public void setRackUSlot(String rackUSlot) {
        this.rackUSlot = rackUSlot;
    }

    public boolean isFlipped() {
        return flipped;
    }

    public void setFlipped(boolean flipped) {
        this.flipped = flipped;
    }

    public AssetLocation(String rack, int rackU, String rackFace, String rackUSlot, boolean flipped) {
        this.rack = rack;
        this.rackU = rackU;
        this.rackFace = rackFace;
        this.rackUSlot = rackUSlot;
        this.flipped = flipped;
    }
    public AssetLocation() {}

    public static AssetLocation of(String rack, int rackU, String rackFace, String rackUSlot, boolean flipped) {
        AssetLocation location = new AssetLocation();
        location.setRack(rack);
        location.setRackU(rackU);
        location.setRackFace(rackFace);
        location.setRackUSlot(rackUSlot);
        location.setFlipped(flipped);
        return location;
    }
}

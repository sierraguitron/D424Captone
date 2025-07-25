package com.sev1.gerri.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import lombok.NonNull;

import java.util.List;

@Entity
@Table(name="ASSET_GROUP")
public class AssetGroup {

    @Id
    @Column(name = "GroupID")
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long groupID;

    @Column(name = "SiteName")
    @NotNull
    private String siteName;

    @Column(name = "State")
    private String state;

    @Column(name = "Phase")
    private String phase;

    @OneToMany(mappedBy = "group")
    @JsonIgnore
    private List<Asset> assets;

    public AssetGroup(AssetGroup otherGroup) {
        this.siteName = otherGroup.siteName;
        this.state = otherGroup.state;
        this.phase = otherGroup.phase;
    }

    @NotNull
    public Long getGroupID() {
        return groupID;
    }

    public void setGroupID(@NotNull Long groupID) {
        this.groupID = groupID;
    }

    public @NonNull String getSiteName() {
        return siteName;
    }

    public void setSiteName(@NonNull String siteName) {
        this.siteName = siteName;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPhase() {
        return phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

    public AssetGroup(@NonNull String siteName, String state, String phase) {
        this.siteName = siteName;
        this.state = state;
        this.phase = phase;
    }
    public AssetGroup() {}

    public static AssetGroup of(String siteName, String state, String phase) {
        AssetGroup group = new AssetGroup();
        group.setSiteName(siteName);
        group.setState(state);
        group.setPhase(phase);
        return group;
    }
}

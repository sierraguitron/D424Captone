package com.sev1.gerri.mocks;

import com.sev1.gerri.entities.AssetLocation;

import java.util.ArrayList;
import java.util.List;

public class AssetLocationBuilder {

    private static final String[] RACKS = {"1A", "1B", "2A", "2B"};
    private static final int[] RACKUs = {1, 2, 3};
    private static final String[] RACKFACEs = {"Left", "Right"};
    private static final String[] RACKFACEUs = {"1", "2", "3"};
    private static final boolean[] FLIPPED = {false, true, false};

    public static AssetLocation build(int index) {
        int i = index % RACKS.length;
        String rack = RACKS[i];
        int rackU = RACKUs[index % RACKUs.length];
        String rackFace = RACKFACEs[index % RACKFACEs.length];
        String rackFaceU = RACKFACEUs[index % RACKFACEUs.length];
        boolean flipped = FLIPPED[index % FLIPPED.length];

        return new AssetLocation(rack, rackU, rackFace, rackFaceU, flipped);
    }

    public static List<AssetLocation> buildList(int count) {
        List<AssetLocation> locations = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            locations.add(build(i));
        }
        return locations;
    }

}

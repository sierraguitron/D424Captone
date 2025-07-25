package com.sev1.gerri.mocks;

import com.sev1.gerri.entities.AssetGroup;

import java.util.ArrayList;
import java.util.List;

public class AssetGroupBuilder {

    private static final String[] SITENAMES = {"Zulu", "Yosemite", "Xerox"};
    private static final String[] STATES = {"Active", "Inactive", "Progress"};
    private static final String[] PHASES = {"Build1", "Build2", "Build3"};

    public static AssetGroup build(int index) {
        int i = index % SITENAMES.length;
        String sitename = SITENAMES[i];
        String state = STATES[i];
        String phase = PHASES[i];

        return new AssetGroup(sitename, state, phase);
    }

    public static List<AssetGroup> buildList(int count) {
        List<AssetGroup> groups = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            groups.add(build(i));
        }
        return groups;
    }

}

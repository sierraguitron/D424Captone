package com.sev1.gerri.mocks;

import com.sev1.gerri.entities.AssetDetail;

import java.util.ArrayList;
import java.util.List;

public class AssetDetailBuilder {

    private static final String[] FUNCTIONS = {"OBRouter", "OBSwitch", "SupRouter", "SupSwitch"};
    private static final String[] PURPOSES = {"OBSet", "SupSet"};
    private static final String[] MBSEPARTS = {"obRouter", "obSwitch", "supRouter", "supSwitch"};
    private static final String[] COMPONENTIDS = {"Cisco", "Juniper"};

    public static AssetDetail build(int index) {
        int i = index % FUNCTIONS.length;
        String function = FUNCTIONS[i];
        String purpose = PURPOSES[index % PURPOSES.length];
        String mbsepart = MBSEPARTS[i];
        String componentId = COMPONENTIDS[index % COMPONENTIDS.length];

        return new AssetDetail(function, purpose, mbsepart, componentId);
    }

    public static List<AssetDetail> buildList(int count) {
        List<AssetDetail> details = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            details.add(build(i));
        }
        return details;
    }
}

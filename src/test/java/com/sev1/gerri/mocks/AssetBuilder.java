package com.sev1.gerri.mocks;

import com.sev1.gerri.entities.*;

import java.util.ArrayList;
import java.util.List;

public class AssetBuilder {

    private static final String[] ASSETIDs = {"100100", "100200", "200999", "299000", "300123"};
    private static final String[] ASSETNAMEs = {"X-XX-XX1", "X-XX-XX2", "Y-YY-YY1", "Y-YY-YY2", "Y-YY-YY3"};
    private static final String[] SERIALNUMs = {"AAAA111", "BBBB22", "C3C3C3", "DDD999", "E4E4EEE"};
    private static final String[] COMMENT = {"test", "hello", "howdy"};

    public static Asset build(int index) {
        int i = index % ASSETIDs.length;
        String assetId = ASSETIDs[i];
        String assetName = ASSETNAMEs[i];
        String serialNum = SERIALNUMs[i];
        String comment = COMMENT[index % COMMENT.length];

        AssetGroup group = AssetGroupBuilder.build(i);
        AssetDetail detail = AssetDetailBuilder.build(i);
        AssetLocation location = AssetLocationBuilder.build(i);

        return new Asset(assetId, assetName, serialNum, comment, group, detail, location);
    }

    public static List<Asset> buildList(int count) {
        List<Asset> assets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            assets.add(build(i));
        }
        return assets;
    }
}

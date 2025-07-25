package com.sev1.gerri.mocks;

import com.sev1.gerri.dto.AssetsDTO;
import java.util.ArrayList;
import java.util.List;

public class AssetDtoBuilder {

        private static final String[] ASSETIDs = {"100100", "100200", "200999", "299000", "300123"};
        private static final String[] ASSETNAMEs = {"X-XX-XX1", "X-XX-XX2", "Y-YY-YY1", "Y-YY-YY2", "Y-YY-YY3"};
        private static final String[] SERIALNUMs = {"AAAA111", "BBBB22", "C3C3C3", "DDD999", "E4E4EEE"};
        private static final String[] FUNCTIONs = {"OBRouter", "OBSwitch", "SupRouter", "SupSwitch"};
        private static final String[] COMPONENTIDs = {"Cisco", "Juniper"};
        private static final String[] SITENAMEs = {"Zulu", "Yosemite", "Xerox"};

        public static AssetsDTO build(int index) {
            int i = index % ASSETIDs.length;
            String assetId = ASSETIDs[i];
            String assetName = ASSETNAMEs[i];
            String serialNum = SERIALNUMs[i];
            String function = FUNCTIONs[index % FUNCTIONs.length];
            String componentId = COMPONENTIDs[index % COMPONENTIDs.length];
            String siteName = SITENAMEs[index % SITENAMEs.length];

            return new AssetsDTO(assetId, assetName, serialNum, function, componentId, siteName);
        }

        public static List<AssetsDTO> buildList(int count) {
            List<AssetsDTO> assetsDTOS = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                assetsDTOS.add(build(i));
            }
            return assetsDTOS;
        }
}

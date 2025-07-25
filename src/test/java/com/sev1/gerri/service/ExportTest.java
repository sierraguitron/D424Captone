package com.sev1.gerri.service;

import com.sev1.gerri.dao.AssetsRepository;
import com.sev1.gerri.dao.DetailsRepository;
import com.sev1.gerri.dao.GroupsRepository;
import com.sev1.gerri.dao.LocationsRepository;
import com.sev1.gerri.dto.AssetsDTO;
import com.sev1.gerri.mocks.AssetDtoBuilder;
import com.sev1.gerri.services.AssetsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class ExportTest {

    @Mock
    private AssetsRepository assetsRepository;

    @Mock
    private GroupsRepository groupsRepository;

    @Mock
    private DetailsRepository detailsRepository;

    @Mock
    private LocationsRepository locationsRepository;

    @InjectMocks
    private AssetsService assetsService;

    @Test
    public void generateCsvTest() throws Exception {
        AssetsDTO dto1 = AssetDtoBuilder.build(0);
        AssetsDTO dto2 = AssetDtoBuilder.build(1);

        byte[] rawBytes = assetsService.generateCsv(List.of(dto1, dto2));
        String csv = new String(rawBytes, StandardCharsets.UTF_8);

        String[] lines = csv.split("\n");

        assertTrue(lines[0].startsWith("Date of report: "),
                "First line must start with 'Date of report: '");
        String expectedHeader = "Asset ID, Asset Name, Serial Number, Detail Function, Detail Component Id, Site Name";
        assertEquals(expectedHeader, lines[1]);

        String expectedRow1 = "100100, X-XX-XX1, AAAA111, OBRouter, Cisco, Zulu";
        String expectedRow2 = "100200, X-XX-XX2, BBBB22, OBSwitch, Juniper, Yosemite";

        String row2 = lines[2].replace("\"", "");
        String row3 = lines[3].replace("\"", "");

        assertEquals(expectedRow1, row2);
        assertEquals(expectedRow2, row3);

        assertEquals(4, lines.length, "Should be exactly 4 lines (date, header, 2 data rows");
    }
}

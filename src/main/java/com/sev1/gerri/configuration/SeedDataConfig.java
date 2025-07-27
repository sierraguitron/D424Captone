package com.sev1.gerri.configuration;

import com.sev1.gerri.dao.*;
import com.sev1.gerri.entities.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class SeedDataConfig {

    @Bean
    public CommandLineRunner seedUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User user = new User();
                user.setUsername("admin");
                user.setPassword(passwordEncoder.encode("myPassword123"));
                userRepository.save(user);
                System.out.println("User created");
            }
        };
    }
    @Bean
    @Profile("dev")
    public CommandLineRunner seedAssets(AssetsRepository assetsRepository, GroupsRepository groupsRepository, DetailsRepository detailsRepository, LocationsRepository locationsRepository) {
        return args -> {
            if (groupsRepository.count() == 0) {
                List<AssetGroup> assetGroups = List.of(
                        AssetGroup.of("Alpha", "A", "Proto"),
                        AssetGroup.of("Beta", "A", "Proto"),
                        AssetGroup.of("Charlie", "A", "Con1"),
                        AssetGroup.of("Delta", "A", "Con1"),
                        AssetGroup.of("Delta2", "A", "Con1")
                );
                groupsRepository.saveAll(assetGroups);
                System.out.println("Groups created");
            }
            if (detailsRepository.count() == 0) {
                List<AssetDetail> assetDetails = List.of(
                        AssetDetail.of("OBSwitch", "OB Set", "obSwitch", "Cisco"),
                        AssetDetail.of("OBRouter", "OB Set", "obRouter", "Juniper"),
                        AssetDetail.of("SupSwitch", "Sup Set", "supSwitch", "Cisco"),
                        AssetDetail.of("SupRouter", "Sup Set", "supRouter", "Juniper"),
                        AssetDetail.of("OBSwitch", "OB Set", "obSwitch", "Juniper")
                );
                detailsRepository.saveAll(assetDetails);
                System.out.println("Details created");
            }
            if (locationsRepository.count() == 0) {
                List<AssetLocation> assetLocations = List.of(
                        AssetLocation.of("1A", 10, "Front", "1", false),
                        AssetLocation.of("1B", 10, "Front", "1", false),
                        AssetLocation.of("1A", 11, "Back", "1", false),
                        AssetLocation.of("1B", 11, "Back", "1", false),
                        AssetLocation.of("1A", 9, "Front", "1", true),
                        AssetLocation.of("1B", 9, "Front", "1", true)
                );
                locationsRepository.saveAll(assetLocations);
                System.out.println("Locations created");
            }
            if (assetsRepository.count() == 0) {
                AssetGroup group = groupsRepository.findById(1L).orElseThrow();
                AssetDetail detail = detailsRepository.findById(4L).orElseThrow();
                AssetLocation location = locationsRepository.findById(1L).orElseThrow();

                Asset asset1 = new Asset();
                asset1.setAssetId("100100");
                asset1.setAssetName("a-su-rout1");
                asset1.setSerialNumber("111ABC222");
                asset1.setComments("....");
                asset1.setGroup(group);
                asset1.setDetail(detail);
                asset1.setLocation(location);
                assetsRepository.save(asset1);

                Asset asset2 = new Asset();
                group = groupsRepository.findById(1L).orElseThrow();
                detail = detailsRepository.findById(5L).orElseThrow();
                location = locationsRepository.findById(2L).orElseThrow();
                asset2.setAssetId("100101");
                asset2.setAssetName("a-ob-swit1");
                asset2.setSerialNumber("222ABC222");
                asset2.setComments("....");
                asset2.setGroup(group);
                asset2.setDetail(detail);
                asset2.setLocation(location);
                assetsRepository.save(asset2);

                Asset asset3 = new Asset();
                group = groupsRepository.findById(3L).orElseThrow();
                detail = detailsRepository.findById(2L).orElseThrow();
                location = locationsRepository.findById(5L).orElseThrow();
                asset3.setAssetId("100102");
                asset3.setAssetName("c-ob-rout1");
                asset3.setSerialNumber("333ABC222");
                asset3.setComments("....");
                asset3.setGroup(group);
                asset3.setDetail(detail);
                asset3.setLocation(location);
                assetsRepository.save(asset3);

                Asset asset4 = new Asset();
                group = groupsRepository.findById(3L).orElseThrow();
                detail = detailsRepository.findById(1L).orElseThrow();
                location = locationsRepository.findById(4L).orElseThrow();
                asset4.setAssetId("200100");
                asset4.setAssetName("c-ob-swit1");
                asset4.setSerialNumber("111DEF222");
                asset4.setComments("....");
                asset4.setGroup(group);
                asset4.setDetail(detail);
                asset4.setLocation(location);
                assetsRepository.save(asset4);

                Asset asset5 = new Asset();
                group = groupsRepository.findById(4L).orElseThrow();
                detail = detailsRepository.findById(3L).orElseThrow();
                location = locationsRepository.findById(5L).orElseThrow();
                asset5.setAssetId("300100");
                asset5.setAssetName("d-su-swit1");
                asset5.setSerialNumber("111GHI222");
                asset5.setComments("....");
                asset5.setGroup(group);
                asset5.setDetail(detail);
                asset5.setLocation(location);
                assetsRepository.save(asset5);

                Asset asset6 = new Asset();
                group = groupsRepository.findById(5L).orElseThrow();
                detail = detailsRepository.findById(3L).orElseThrow();
                location = locationsRepository.findById(3L).orElseThrow();
                asset6.setAssetId("301100");
                asset6.setAssetName("d2-su-swit1");
                asset6.setSerialNumber("111JKL222");
                asset6.setComments("....");
                asset6.setGroup(group);
                asset6.setDetail(detail);
                asset6.setLocation(location);
                assetsRepository.save(asset6);

                System.out.println("Seeded assets");
            }
        };
    }
}

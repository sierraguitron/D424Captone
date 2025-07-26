package com.sev1.gerri.controllers;

import com.sev1.gerri.entities.Asset;
import com.sev1.gerri.services.AssetsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class mainController {

    private final AssetsService assetsService;

    public mainController(AssetsService assetsService) {
        this.assetsService = assetsService;
    }

    @GetMapping("/login")
    public String goLogin() {
        return "login";
    }

    @GetMapping("/assets")
    public String goAssets(Model model) {
        model.addAttribute("pageTitle", "Assets Table");
        model.addAttribute("activePage", "home");
        model.addAttribute("bodyContent", "assets");
        return "layout";

    }
    @GetMapping("/assetDetails")
    public String goAssetDetails(Model model) {
        model.addAttribute("pageTitle", "Asset Details");
        model.addAttribute("activePage", "details");
        model.addAttribute("bodyContent", "assetDetails");
        return "layout";
    }
    @GetMapping("/assetGroups")
    public String goAssetGroups(Model model) {
        model.addAttribute("pageTitle", "Asset Groups");
        model.addAttribute("activePage", "groups");
        model.addAttribute("bodyContent", "assetGroups");
        return "layout";
    }
    @GetMapping("/assetLocations")
    public String goAssetLocations(Model model) {
        model.addAttribute("pageTitle", "Asset Locations");
        model.addAttribute("activePage", "locations");
        model.addAttribute("bodyContent", "assetLocations");
        return "layout";
    }
    @GetMapping("/createAsset") 
    public String goCreate(Model model) {
        model.addAttribute("pageTitle", "Create Asset");
        model.addAttribute("activePage", "home");
        model.addAttribute("bodyContent", "createAsset");
        return "layout";
    }
    @GetMapping("/assetSpecs")
    public String goAssetSpecs(@RequestParam("assetId") String assetId, Model model) {
        Optional<Asset> assetSpecs = assetsService.findByAssetId(assetId);
        if (assetSpecs.isPresent()) {model.addAttribute("specs", assetSpecs.get());
        } else {
            model.addAttribute("errorMessage", "Asset not found for ID: " + assetId);
            model.addAttribute("bodyContent", "assetSpecs");
            return "layout";
        }
        model.addAttribute("pageTitle", "Asset Specs");
        model.addAttribute("activePage", "assetSpecs");
        model.addAttribute("bodyContent", "assetSpecs");
        return "layout";
    }
    @GetMapping("/editAsset")
    public String goEditAsset(@RequestParam("assetId") String assetId, Model model) {
        Optional<Asset> asset = assetsService.findByAssetId(assetId);
        if (asset.isPresent()) {model.addAttribute("specs", asset.get());
        } else {
            model.addAttribute("errorMessage", "Asset not found for ID: " + assetId);
            model.addAttribute("bodyContent", "assetSpecs");
            return "layout";
        }

        model.addAttribute("pageTitle", "Edit Asset");
        model.addAttribute("activePage", "home");
        model.addAttribute("bodyContent", "editAsset");
        return "layout";
    }
}

package com.sev1.gerri.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class mainController {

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
    
}

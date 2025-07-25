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
        model.addAttribute("activePage", "assets");
        model.addAttribute("bodyContent", "assets");
        return "layout";

    }

    @GetMapping("/createAsset") 
    public String goCreate(Model model) {
        model.addAttribute("pageTitle", "Create Asset");
        model.addAttribute("activePage", "table");
        model.addAttribute("bodyContent", "createAsset");
        return "layout";
    }
    
}

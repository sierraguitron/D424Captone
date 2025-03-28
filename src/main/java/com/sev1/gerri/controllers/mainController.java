package com.sev1.gerri.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class mainController {
    
    @GetMapping("/")
    public String goHome(Model model) {
        model.addAttribute("pageTitle", "Gerri Database");
        model.addAttribute("activePage", "home");
        model.addAttribute("bodyContent", "home");
        return "layout";
    }

    @GetMapping("/assets")
    public String goAssets(Model model) {
        model.addAttribute("pageTitle", "Assets Table");
        model.addAttribute("activePage", "tables");
        return "assets";

    }
    
}

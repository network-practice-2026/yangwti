package com.netlab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ScenarioController {

    @GetMapping("/scenario")
    public String scenario() {
        return "scenario";
    }
}

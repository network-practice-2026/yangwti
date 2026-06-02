package com.netlab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class KnowledgePageController {

    @GetMapping("/knowledge")
    public String knowledge() {
        return "knowledge";
    }
}

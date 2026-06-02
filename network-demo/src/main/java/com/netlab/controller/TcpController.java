package com.netlab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TcpController {

    @GetMapping("/tcp")
    public String tcp() {
        return "tcp";
    }
}

package com.ogulcan.notely.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealtCheckController {

    @GetMapping("/health")
    public Map<String, String> healthCheck(){
        return Map.of("status", "Application is running");
    }
}

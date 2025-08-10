package com.ogulcan.notely.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo") // A sample protected endpoint path.
public class DemoController {

    @GetMapping
    public ResponseEntity<String> sayHello(Authentication authentication) {
        // Spring Security automatically injects the Authentication object if the user is authenticated.
        // We can get the user's name (or the whole UserDetails object) from it.
        String username = authentication.getName();
        return ResponseEntity.ok("Korumalı endpoint'ten merhaba, " + username + "!");
    }
}
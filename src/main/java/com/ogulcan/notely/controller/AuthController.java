package com.ogulcan.notely.controller;

import com.ogulcan.notely.dto.AuthResponseDTO;
import com.ogulcan.notely.dto.LoginRequestDTO;
import com.ogulcan.notely.dto.RegisterRequestDTO;
import com.ogulcan.notely.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;

    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser
            (@Valid @RequestBody RegisterRequestDTO registerRequest){

        authService.registerUser(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> loginUser (@Valid @RequestBody LoginRequestDTO loginRequest){
        return ResponseEntity.ok(authService.loginUser(loginRequest));
    }
}

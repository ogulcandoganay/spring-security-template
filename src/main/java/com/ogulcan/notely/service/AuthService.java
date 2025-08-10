package com.ogulcan.notely.service;

import com.ogulcan.notely.dto.AuthResponseDTO;
import com.ogulcan.notely.dto.LoginRequestDTO;
import com.ogulcan.notely.dto.RegisterRequestDTO;
import com.ogulcan.notely.entity.User;
import com.ogulcan.notely.repository.UserRepository;
import com.ogulcan.notely.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    // Login method
    public AuthResponseDTO loginUser(LoginRequestDTO loginRequest) {

        // Trigger Spring Security's authentication mechanism
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );

        // If authentication is successful, retrieve the user from the database
        var user = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Generate a JWT for the user
        var jwtToken = jwtService.generateToken(user);

        // Return the token inside a DTO
        return new AuthResponseDTO(jwtToken);
    }


    // Register method
    public User registerUser(RegisterRequestDTO registerRequestDTO) {

        // Check if the username or email is already taken
        if (userRepository.existsByUsername(registerRequestDTO.username())) {
            throw new IllegalArgumentException("Error: Username is already taken!");

        }

        if (userRepository.existsByEmail(registerRequestDTO.email())) {
            throw new IllegalArgumentException("Error: Email is already in use!");
        }

        // Create a new User object from the DTO data
        User user = User.builder()
                .username(registerRequestDTO.username())
                .email(registerRequestDTO.email())
                .password(passwordEncoder.encode(registerRequestDTO.password()))
                .build();

        // Save the new user into the database
        return userRepository.save(user);
    }
}


package com.example.employee_api.service;


import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.employeeapi.dto.*;
import com.example.employeeapi.entity.AppUser;
import com.example.employee_api.repository.*;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        AppUser user = new AppUser();

        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole("USER");

        AppUser savedUser = userRepository.save(user);

        String token = jwtService.generateToken(
            savedUser.getUsername(),
            savedUser.getRole()
        );

        return new AuthResponse(
            token, "Bearer",
            savedUser.getUsername(),
            savedUser.getRole()
        );
    }

    public AuthResponse login(LoginRequest request) {

        Authentication authentication =
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.username(),
                    request.password()
                )
            );

        String username = authentication.getName();

        AppUser user = userRepository.findByUsername(username)
                .orElseThrow();

        String token = jwtService.generateToken(
            username,
            user.getRole()
        );

        return new AuthResponse(
            token, "Bearer", username, user.getRole()
        );
    }
}
package com.github.potap322.taskmanager.auth;

import com.github.potap322.taskmanager.auth.dto.AuthResponse;
import com.github.potap322.taskmanager.auth.dto.LoginRequest;
import com.github.potap322.taskmanager.security.CustomUserDetails;
import com.github.potap322.taskmanager.security.jwt.JwtProperties;
import com.github.potap322.taskmanager.security.jwt.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final AuthenticationManager authenticationManager;

    public AuthService(JwtService jwtService, JwtProperties jwtProperties, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password()));

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        AuthResponse authResponse = new AuthResponse(jwtService.generateToken(userDetails), "Bearer", jwtProperties.expiration().toSeconds());

        return authResponse;

    }

}

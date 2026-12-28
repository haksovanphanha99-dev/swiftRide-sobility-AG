package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.dto.AuthDtos.*;
import com.swiftride.swiftRide_mobility_ag.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService auth;

    public AuthController(AuthService auth) { this.auth = auth; }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) { return auth.register(req); }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) { return auth.login(req); }

    // Placeholder so the frontend's forgot-password form works. No email is sent yet.
    @PostMapping("/forgot-password")
    public Map<String, Boolean> forgot(@RequestBody Map<String, String> body) {
        return Map.of("ok", true);
    }

    @GetMapping("/me")
    public UserDto me(@AuthenticationPrincipal Jwt jwt) { return auth.me(jwt); }
}
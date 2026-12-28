package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.dto.AuthDtos.*;
import com.swiftride.swiftRide_mobility_ag.exception.ApiException;
import com.swiftride.swiftRide_mobility_ag.model.User;
import com.swiftride.swiftRide_mobility_ag.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {
    private static final String BAD_LOGIN = "Email or password is incorrect.";

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final TokenService tokens;

    public AuthService(UserRepository users, PasswordEncoder encoder, TokenService tokens) {
        this.users = users;
        this.encoder = encoder;
        this.tokens = tokens;
    }

    public AuthResponse register(RegisterRequest req) {
        String email = normalize(req.email());
        if (users.existsByEmail(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }
        User u = new User();
        u.setName(req.fullName().trim());
        u.setEmail(email);
        u.setPhone(req.phone().trim());
        u.setPassword(encoder.encode(req.password()));
        u.setRole("customer"); // sign-up can never create an admin
        users.save(u);
        return new AuthResponse(UserDto.from(u), tokens.issue(u));
    }

    public AuthResponse login(LoginRequest req) {
        User u = users.findByEmail(normalize(req.email()))
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, BAD_LOGIN));
        if (!encoder.matches(req.password(), u.getPassword())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, BAD_LOGIN);
        }
        return new AuthResponse(UserDto.from(u), tokens.issue(u));
    }

    public UserDto me(Jwt jwt) {
        return users.findById(Long.valueOf(jwt.getSubject()))
                .map(UserDto::from)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Please log in again."));
    }

    private static String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
package com.swiftride.swiftRide_mobility_ag.dto;

import com.swiftride.swiftRide_mobility_ag.model.User;
import jakarta.validation.constraints.*;

public final class AuthDtos {
    private AuthDtos() {}

    public record RegisterRequest(
        @NotBlank(message = "Enter your full name.") @Size(min = 2, message = "Enter your full name.") String fullName,
        @NotBlank(message = "Enter a valid email.") @Email(message = "Enter a valid email.") String email,
        @NotBlank(message = "Enter your phone number.") String phone,
        @Size(min = 8, max = 72, message = "Use 8 to 72 characters.") String password) {}

    public record LoginRequest(
        @NotBlank(message = "Enter a valid email.") String email,
        @NotBlank(message = "Enter your password.") String password) {}

    public record UserDto(String id, String name, String email, String role) {
        public static UserDto from(User u) {
            return new UserDto(String.valueOf(u.getId()), u.getName(), u.getEmail(),
                    u.getRole().toLowerCase());
        }
    }

    public record AuthResponse(UserDto user, String accessToken) {}
}
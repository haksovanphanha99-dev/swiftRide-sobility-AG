package com.swiftride.swiftRide_mobility_ag.config;

import com.swiftride.swiftRide_mobility_ag.model.User;
import com.swiftride.swiftRide_mobility_ag.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {

    @Bean
    CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder,
                                @Value("${app.admin.email}") String email,
                                @Value("${app.admin.password}") String password) {
        return args -> {
            String normalized = email.trim().toLowerCase();
            if (password.isBlank() || users.existsByEmail(normalized)) return;

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail(normalized);
            admin.setPassword(encoder.encode(password)); // stores the BCrypt hash
            admin.setRole("admin");
            users.save(admin);
        };
    }
}
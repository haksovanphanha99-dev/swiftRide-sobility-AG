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
    CommandLineRunner seedAdmin(
            UserRepository users,
            PasswordEncoder encoder,
            @Value("${app.admin.email}") String email,
            @Value("${app.admin.password}") String password,
            @Value("${app.admin.reset-password:false}") boolean resetPassword) {

        return args -> {
            String normalized = email.trim().toLowerCase();

            User admin = users.findByEmail(normalized)
                    .orElse(null);

            if (admin == null) {
                admin = new User();
                admin.setName("Admin");
                admin.setEmail(normalized);
                admin.setRole("admin");
            } else if (!resetPassword) {
                return;
            }

            admin.setPassword(encoder.encode(password));
            users.save(admin);

            System.out.println("Admin account password initialized or reset.");
        };
    }
}
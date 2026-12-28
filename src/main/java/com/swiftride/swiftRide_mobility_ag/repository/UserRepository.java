package com.swiftride.swiftRide_mobility_ag.repository;

import com.swiftride.swiftRide_mobility_ag.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}

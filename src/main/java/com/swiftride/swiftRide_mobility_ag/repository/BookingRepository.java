package com.swiftride.swiftRide_mobility_ag.repository;

import com.swiftride.swiftRide_mobility_ag.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findByUserId(Long userId);
}
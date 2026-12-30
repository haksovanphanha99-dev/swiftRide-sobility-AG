package com.swiftride.swiftRide_mobility_ag.repository;

import com.swiftride.swiftRide_mobility_ag.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, String> {

    List<Schedule> findByBusIdAndDate(String busId, LocalDate date);
}
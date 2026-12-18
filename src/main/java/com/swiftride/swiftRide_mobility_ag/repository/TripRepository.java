package com.swiftride.swiftRide_mobility_ag.repository;

import com.swiftride.swiftRide_mobility_ag.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, String> {

    // Uses idx_trip_route_date (from_city, to_city, travel_date)
    List<Trip> findByFromCityAndToCityAndTravelDateOrderByDepartureAsc(
            String fromCity, String toCity, LocalDate travelDate);
}
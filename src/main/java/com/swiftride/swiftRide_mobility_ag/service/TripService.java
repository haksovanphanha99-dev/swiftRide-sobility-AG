package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Trip;

import java.time.LocalDate;
import java.util.List;

public interface TripService {

    List<Trip> search(String from, String to, LocalDate date);

    Trip getById(String id);

    Trip create(Trip trip);

    Trip update(String id, Trip trip);

    void delete(String id);
}
package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Trip;
import com.swiftride.swiftRide_mobility_ag.repository.TripRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;

    public TripServiceImpl(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    @Override
    public List<Trip> search(String from, String to, LocalDate date) {
        List<Trip> trips = tripRepository
                .findByFromCityAndToCityAndTravelDateOrderByDepartureAsc(from, to, date);

        // bestValue is @Transient, so it is computed here:
        // cheapest trip that still has seats
        trips.stream()
             .filter(t -> t.getSeatsLeft() > 0)
             .min(Comparator.comparing(Trip::getPrice))
             .ifPresent(t -> t.setBestValue(true));

        return trips;
    }

    @Override
    public Trip getById(String id) {
        return tripRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Trip not found: " + id));
    }
}
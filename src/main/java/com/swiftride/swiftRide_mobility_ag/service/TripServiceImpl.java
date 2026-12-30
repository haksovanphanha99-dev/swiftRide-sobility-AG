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
        boolean hasFrom = from != null && !from.isBlank();
        boolean hasTo = to != null && !to.isBlank();
        boolean hasDate = date != null;

        List<Trip> trips;

        if (!hasFrom && !hasTo && !hasDate) {
            trips = tripRepository.findAll();

            trips.sort(
                Comparator.comparing(Trip::getTravelDate)
                    .thenComparing(Trip::getDeparture)
            );

        } else if (hasFrom && hasTo && hasDate) {

            trips = tripRepository
                .findByFromCityIgnoreCaseAndToCityIgnoreCaseAndTravelDateOrderByDepartureAsc(
                    from.trim(), to.trim(), date
                );

        } else {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Provide from, to, and date together"
            );
        }

        trips.forEach(t -> t.setBestValue(false));

        trips.stream()
            .filter(t -> t.getSeatsLeft() > 0)
            .min(Comparator.comparing(Trip::getPrice))
            .ifPresent(t -> t.setBestValue(true));

        return trips;
    }

    @Override
    public Trip getById(String id) {
        if (id == null || id.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Trip id is required"
            );
        }

        return tripRepository.findById(id.trim())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Trip not found: " + id
            ));
    }

    // Create a new trip
    @Override
    @Transactional
    public Trip create(Trip trip) {

        if (trip == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Trip data is required"
            );
        }

        return tripRepository.save(trip);
    }

    // Update an existing trip
    @Override
    @Transactional
    public Trip update(String id, Trip trip) {
        Trip existing = getById(id);
        trip.setId(existing.getId());
        return tripRepository.save(trip);
    }

    // Delete a trip
    @Override
    @Transactional
    public void delete(String id) {
        Trip existing = getById(id);
        tripRepository.delete(existing);
    }
}
package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.model.Trip;
import com.swiftride.swiftRide_mobility_ag.service.TripService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping
    public List<Trip> search(
            @RequestParam(name = "from", required = false) String from,
            @RequestParam(name = "to", required = false) String to,
            @RequestParam(name = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        return tripService.search(from, to, date);
    }

    @GetMapping("/{id}")
    public Trip getById(@PathVariable("id") String id) {
        return tripService.getById(id);
    }

    @PostMapping
    public Trip create(@RequestBody Trip trip) {
        return tripService.create(trip);
    }

    @PutMapping("/{id}")
    public Trip update(@PathVariable("id") String id, @RequestBody Trip trip) {
        return tripService.update(id, trip);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") String id) {
        tripService.delete(id);
    }
}
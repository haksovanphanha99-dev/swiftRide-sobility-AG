package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.model.Trip;
import com.swiftride.swiftRide_mobility_ag.service.TripService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
@CrossOrigin(origins = "http://localhost:3000") // Next.js dev server
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // GET /api/trips?from=Geneva&to=Zurich&date=2026-12-20
    @GetMapping
    public List<Trip> search(@RequestParam String from,
                             @RequestParam String to,
                             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return tripService.search(from, to, date);
    }

    // GET /api/trips/T-0001
    @GetMapping("/{id}")
    public Trip getById(@PathVariable String id) {
        return tripService.getById(id);
    }
}
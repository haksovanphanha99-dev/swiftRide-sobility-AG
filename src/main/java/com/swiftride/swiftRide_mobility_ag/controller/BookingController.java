package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.model.Booking;
import com.swiftride.swiftRide_mobility_ag.repository.BookingRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository repo;

    public BookingController(BookingRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Booking> all() {
        return repo.findAll();
    }

    @GetMapping("/my")
    public List<Booking> my(@RequestParam Long userId) {
        return repo.findByUserId(userId);
    }

    @PostMapping
    public Booking create(@RequestBody Booking b) {
        return repo.save(b);
    }

    @PutMapping("/{id}/status")
    public Booking updateStatus(@PathVariable String id,
                                @RequestBody Map<String, String> body) {
        Booking b = repo.findById(id).orElseThrow();
        b.setStatus(body.get("status"));
        return repo.save(b);
    }
}
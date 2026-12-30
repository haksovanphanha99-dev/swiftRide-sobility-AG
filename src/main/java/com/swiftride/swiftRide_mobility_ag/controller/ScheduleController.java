package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.model.Schedule;
import com.swiftride.swiftRide_mobility_ag.model.ScheduleStatus;
import com.swiftride.swiftRide_mobility_ag.service.ScheduleService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "http://localhost:3000")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    record StatusRequest(ScheduleStatus status) {}

    @GetMapping
    public List<Schedule> getAll() {
        return scheduleService.getAll();
    }

    @GetMapping("/{id}")
    public Schedule getById(@PathVariable("id") String id) {
        return scheduleService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Schedule create(@RequestBody Schedule schedule) {
        return scheduleService.create(schedule);
    }

    @PutMapping("/{id}")
    public Schedule update(@PathVariable("id") String id, @RequestBody Schedule schedule) {
        return scheduleService.update(id, schedule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") String id) {
        scheduleService.delete(id);
    }

    // Pause / Resume
    @PatchMapping("/{id}/status")
    public Schedule setStatus(@PathVariable("id") String id, @RequestBody StatusRequest request) {
        return scheduleService.setStatus(id, request.status());
    }
}
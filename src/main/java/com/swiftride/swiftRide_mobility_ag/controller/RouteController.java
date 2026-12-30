package com.swiftride.swiftRide_mobility_ag.controller;

import com.swiftride.swiftRide_mobility_ag.model.Route;
import com.swiftride.swiftRide_mobility_ag.service.RouteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping
    public List<Route> getAll() {
        return routeService.getAll();
    }

    @GetMapping("/{id}")
    public Route getById(@PathVariable("id") String id) {
        return routeService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Route create(@RequestBody Route route) {
        return routeService.create(route);
    }

    @PutMapping("/{id}")
    public Route update(@PathVariable("id") String id, @RequestBody Route route) {
        return routeService.update(id, route);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") String id) {
        routeService.delete(id);
    }
}
package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Route;
import com.swiftride.swiftRide_mobility_ag.model.RouteStatus;
import com.swiftride.swiftRide_mobility_ag.repository.RouteRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;

    public RouteServiceImpl(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    @Override
    public List<Route> getAll() {
        return routeRepository.findAll(Sort.by("id"));
    }

    @Override
    public Route getById(String id) {
        return routeRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Route not found: " + id
            ));
    }

    @Override
    @Transactional
    public Route create(Route route) {
        validate(route);
        route.setId(nextId()); // ignores the "New" sent by the form
        return routeRepository.save(route);
    }

    @Override
    @Transactional
    public Route update(String id, Route route) {
        Route existing = getById(id);
        validate(route);
        route.setId(existing.getId());
        return routeRepository.save(route);
    }

    @Override
    @Transactional
    public void delete(String id) {
        routeRepository.delete(getById(id));
    }

    // RT-001, RT-002, ...
    private String nextId() {
        int max = routeRepository.findAll().stream()
            .map(Route::getId)
            .filter(id -> id.matches("RT-\\d+"))
            .mapToInt(id -> Integer.parseInt(id.substring(3)))
            .max()
            .orElse(0);

        return String.format("RT-%03d", max + 1);
    }

    private void validate(Route r) {
        if (isBlank(r.getFromCity()) || isBlank(r.getToCity())
                || isBlank(r.getFromStop()) || isBlank(r.getToStop())) {
            throw badRequest("Please fill in all fields.");
        }

        r.setFromCity(r.getFromCity().trim());
        r.setToCity(r.getToCity().trim());
        r.setFromStop(r.getFromStop().trim());
        r.setToStop(r.getToStop().trim());

        if (r.getFromCity().equalsIgnoreCase(r.getToCity())) {
            throw badRequest("Departure and destination must be different.");
        }
        if (r.getDistance() == null || r.getDistance() <= 0
                || r.getDuration() == null || r.getDuration() <= 0) {
            throw badRequest("Distance and duration must be more than 0.");
        }
        if (r.getStatus() == null) {
            r.setStatus(RouteStatus.ACTIVE);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
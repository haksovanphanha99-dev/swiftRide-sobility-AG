package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Schedule;
import com.swiftride.swiftRide_mobility_ag.model.ScheduleStatus;
import com.swiftride.swiftRide_mobility_ag.repository.RouteRepository;
import com.swiftride.swiftRide_mobility_ag.repository.ScheduleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class ScheduleServiceImpl implements ScheduleService {

    // Same seat numbers as the admin page, until there is a Bus table
    private static final Map<String, Integer> BUS_SEATS = Map.of(
        "BUS-001", 24, "BUS-002", 28, "BUS-003", 20, "BUS-005", 28, "BUS-006", 24
    );

    private final ScheduleRepository scheduleRepository;
    private final RouteRepository routeRepository;

    public ScheduleServiceImpl(ScheduleRepository scheduleRepository, RouteRepository routeRepository) {
        this.scheduleRepository = scheduleRepository;
        this.routeRepository = routeRepository;
    }

    @Override
    public List<Schedule> getAll() {
        return scheduleRepository.findAll(Sort.by("date", "departure"));
    }

    @Override
    public Schedule getById(String id) {
        return scheduleRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Schedule not found: " + id
            ));
    }

    @Override
    @Transactional
    public Schedule create(Schedule schedule) {
        schedule.setId(nextId());
        schedule.setSold(0);
        validate(schedule);
        return scheduleRepository.save(schedule);
    }

    @Override
    @Transactional
    public Schedule update(String id, Schedule schedule) {
        Schedule existing = getById(id);
        schedule.setId(existing.getId());
        schedule.setSold(existing.getSold()); // the form cannot change sold seats
        validate(schedule);
        return scheduleRepository.save(schedule);
    }

    @Override
    @Transactional
    public Schedule setStatus(String id, ScheduleStatus status) {
        if (status == null) {
            throw badRequest("Status is required.");
        }
        Schedule existing = getById(id);
        existing.setStatus(status);
        return scheduleRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(String id) {
        scheduleRepository.delete(getById(id));
    }

    // SR 101, SR 102, ...
    private String nextId() {
        int max = scheduleRepository.findAll().stream()
            .map(Schedule::getId)
            .filter(id -> id.matches("SR \\d+"))
            .mapToInt(id -> Integer.parseInt(id.substring(3)))
            .max()
            .orElse(100);

        return "SR " + (max + 1);
    }

    private void validate(Schedule s) {
        if (s.getRouteId() == null || s.getBusId() == null || s.getDate() == null
                || s.getDeparture() == null || s.getArrival() == null) {
            throw badRequest("Please fill in all fields.");
        }
        if (!routeRepository.existsById(s.getRouteId())) {
            throw badRequest("Route not found: " + s.getRouteId());
        }
        Integer seats = BUS_SEATS.get(s.getBusId());
        if (seats == null) {
            throw badRequest("Bus not found: " + s.getBusId());
        }
        if (!s.getArrival().isAfter(s.getDeparture())) {
            throw badRequest("Arrival must be after departure.");
        }
        if (s.getPrice() == null || s.getPrice().signum() <= 0) {
            throw badRequest("Ticket price must be more than 0.");
        }
        if (s.getSold() > seats) {
            throw badRequest("This bus has fewer seats than already sold.");
        }
        if (s.getStatus() == null) {
            s.setStatus(ScheduleStatus.OPEN);
        }

        // Same bus, same day, overlapping time
        scheduleRepository.findByBusIdAndDate(s.getBusId(), s.getDate()).stream()
            .filter(o -> !o.getId().equals(s.getId()))
            .filter(o -> s.getDeparture().isBefore(o.getArrival())
                    && o.getDeparture().isBefore(s.getArrival()))
            .findFirst()
            .ifPresent(o -> {
                throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    s.getBusId() + " is already used by " + o.getId() + "."
                );
            });
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Schedule;
import com.swiftride.swiftRide_mobility_ag.model.ScheduleStatus;

import java.util.List;

public interface ScheduleService {

    List<Schedule> getAll();

    Schedule getById(String id);

    Schedule create(Schedule schedule);

    Schedule update(String id, Schedule schedule);

    Schedule setStatus(String id, ScheduleStatus status);

    void delete(String id);
}
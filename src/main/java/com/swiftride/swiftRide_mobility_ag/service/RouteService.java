package com.swiftride.swiftRide_mobility_ag.service;

import com.swiftride.swiftRide_mobility_ag.model.Route;

import java.util.List;

public interface RouteService {

    List<Route> getAll();

    Route getById(String id);

    Route create(Route route);

    Route update(String id, Route route);

    void delete(String id);
}
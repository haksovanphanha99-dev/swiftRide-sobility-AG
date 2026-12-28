package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    @Column(length = 20)
    private String id;

    // JSON uses "from" and "to", the same names as the frontend
    @JsonProperty("from")
    @Column(name = "from_city", nullable = false)
    private String fromCity;

    @JsonProperty("to")
    @Column(name = "to_city", nullable = false)
    private String toCity;

    // Miles
    @Column(nullable = false)
    private Integer distance;

    // Minutes
    @Column(nullable = false)
    private Integer duration;

    @Column(name = "from_stop", nullable = false)
    private String fromStop;

    @Column(name = "to_stop", nullable = false)
    private String toStop;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private RouteStatus status = RouteStatus.ACTIVE;

    public Route() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFromCity() {
        return fromCity;
    }

    public void setFromCity(String fromCity) {
        this.fromCity = fromCity;
    }

    public String getToCity() {
        return toCity;
    }

    public void setToCity(String toCity) {
        this.toCity = toCity;
    }

    public Integer getDistance() {
        return distance;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getFromStop() {
        return fromStop;
    }

    public void setFromStop(String fromStop) {
        this.fromStop = fromStop;
    }

    public String getToStop() {
        return toStop;
    }

    public void setToStop(String toStop) {
        this.toStop = toStop;
    }

    public RouteStatus getStatus() {
        return status;
    }

    public void setStatus(RouteStatus status) {
        this.status = status;
    }
}
package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "schedules")
public class Schedule {

    @Id
    @Column(length = 20)
    private String id;

    @Column(name = "route_id", nullable = false, length = 20)
    private String routeId;

    @Column(name = "bus_id", nullable = false, length = 20)
    private String busId;

    @Column(name = "travel_date", nullable = false)
    private LocalDate date;

    @JsonFormat(pattern = "HH:mm")
    @Column(nullable = false)
    private LocalTime departure;

    @JsonFormat(pattern = "HH:mm")
    @Column(nullable = false)
    private LocalTime arrival;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer sold = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private ScheduleStatus status = ScheduleStatus.OPEN;

    public Schedule() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getBusId() { return busId; }
    public void setBusId(String busId) { this.busId = busId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getDeparture() { return departure; }
    public void setDeparture(LocalTime departure) { this.departure = departure; }

    public LocalTime getArrival() { return arrival; }
    public void setArrival(LocalTime arrival) { this.arrival = arrival; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getSold() { return sold; }
    public void setSold(Integer sold) { this.sold = sold; }

    public ScheduleStatus getStatus() { return status; }
    public void setStatus(ScheduleStatus status) { this.status = status; }
}
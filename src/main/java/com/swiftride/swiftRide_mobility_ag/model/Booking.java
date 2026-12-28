package com.swiftride.swiftRide_mobility_ag.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    private String id;
    private String ref;
    private String customer;
    private String email;
    private String phone;

    @Column(name = "from_city")   private String from;
    @Column(name = "to_city")     private String to;
    @Column(name = "dep_date")    private String date;
    @Column(name = "dep_time")    private String time;
    @Column(name = "arrive_time") private String arrive;

    private double total;
    private double ticket;
    private double fee;
    private String status;
    private boolean paid;
    private String service;
    private String schedule;
    private String bus;
    private String seat;
    private String card;
    private Long userId;
}
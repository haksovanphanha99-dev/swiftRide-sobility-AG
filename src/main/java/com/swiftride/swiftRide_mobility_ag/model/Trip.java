package com.swiftride.swiftRide_mobility_ag.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "trips",
    indexes = @Index(
        name = "idx_trip_route_date",
        columnList = "from_city, to_city, travel_date"
    )
)
public class Trip {

    @Id
    @Column(length = 20)
    private String id;

    @Column(name = "from_city", nullable = false)
    private String fromCity;

    @Column(name = "to_city", nullable = false)
    private String toCity;

    @Column(name = "travel_date", nullable = false)
    private LocalDate travelDate;

    @Column(nullable = false)
    private LocalTime departure;

    @Column(nullable = false)
    private LocalTime arrival;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "bus_type", nullable = false, length = 20)
    private BusType busType;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Column(name = "seats_left", nullable = false)
    private Integer seatsLeft;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "trip_amenities",
        joinColumns = @JoinColumn(name = "trip_id")
    )
    @Column(name = "amenity")
    private List<String> amenities = new ArrayList<>();

    @Transient
    @JsonProperty("bestValue")
    private boolean bestValue;

    protected Trip() {}

    // Constructor for creating Trip objects from JSON
    @JsonCreator
    public Trip(
        @JsonProperty("id") String id,
        @JsonProperty("from") String fromCity,
        @JsonProperty("to") String toCity,
        @JsonProperty("date")
        @JsonFormat(pattern = "yyyy-MM-dd") LocalDate travelDate,
        @JsonProperty("departure")
        @JsonFormat(pattern = "HH:mm") LocalTime departure,
        @JsonProperty("arrival")
        @JsonFormat(pattern = "HH:mm") LocalTime arrival,
        @JsonProperty("durationMinutes") Integer durationMinutes,
        @JsonProperty("busType") BusType busType,
        @JsonProperty("price") BigDecimal price,
        @JsonProperty("seatsLeft") Integer seatsLeft,
        @JsonProperty("amenities") List<String> amenities
    ) {
        this.id = id;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.travelDate = travelDate;
        this.departure = departure;
        this.arrival = arrival;
        this.durationMinutes = durationMinutes;
        this.busType = busType;
        this.price = price;
        this.seatsLeft = seatsLeft;
        this.amenities = amenities == null
            ? new ArrayList<>()
            : new ArrayList<>(amenities);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @JsonProperty("from")
    public String getFromCity() {
        return fromCity;
    }

    @JsonProperty("to")
    public String getToCity() {
        return toCity;
    }

    @JsonProperty("date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    public LocalDate getTravelDate() {
        return travelDate;
    }

    @JsonFormat(pattern = "HH:mm")
    public LocalTime getDeparture() {
        return departure;
    }

    @JsonFormat(pattern = "HH:mm")
    public LocalTime getArrival() {
        return arrival;
    }

    @JsonIgnore
    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    @JsonProperty("duration")
    public String getDuration() {
        if (durationMinutes == null) {
            return null;
        }

        int h = durationMinutes / 60;
        int m = durationMinutes % 60;

        return m == 0 ? h + "h" : h + "h " + m + "m";
    }

    public BusType getBusType() {
        return busType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getSeatsLeft() {
        return seatsLeft;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public boolean isBestValue() {
        return bestValue;
    }

    public void setBestValue(boolean bestValue) {
        this.bestValue = bestValue;
    }
}
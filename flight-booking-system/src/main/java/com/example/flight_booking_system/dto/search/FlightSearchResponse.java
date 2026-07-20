package com.example.flight_booking_system.dto.search;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlightSearchResponse {

    private Long flightId;

    private Long flightDateId;

    private String airlineName;

    private String flightNumber;

    private String sourceAirport;

    private String destinationAirport;

    private LocalTime departureTime;

    private LocalTime arrivalTime;

    private String duration;

    private LocalDate journeyDate;

    private Double fare;

    private Integer availableSeats;

    private Integer totalSeats;

    private String status;


    // Generate Getters and Setters
}
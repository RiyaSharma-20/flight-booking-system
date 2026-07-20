package com.example.flight_booking_system.dto.flight;

import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class FlightResponse {

    private Long flightId;

    private String airlineName;

    private String flightNumber;

    private String sourceAirport;

    private String destinationAirport;

    private LocalTime departureTime;

    private LocalTime arrivalTime;

    private String duration;

    // private Double price;

    private Integer totalSeats;

    // private Integer availableSeats;

    // private String flightStatus;

    // public FlightResponse() {
    // }

    // Generate Getters and Setters
}

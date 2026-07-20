package com.example.flight_booking_system.dto.flightdate;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FlightDateResponse {

    private Long flightDateId;

    private String airlineName;

    private String flightNumber;

    private String sourceAirport;

    private String destinationAirport;

    private LocalDate journeyDate;

    private Double fare;

    private Integer availableSeats;

    private String status;

  
    // Generate Getters & Setters
}


    

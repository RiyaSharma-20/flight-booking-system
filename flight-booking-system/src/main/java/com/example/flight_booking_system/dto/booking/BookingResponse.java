package com.example.flight_booking_system.dto.booking;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookingResponse {

    private Long bookingId;

    private String bookingReference;

    private String airlineName;

    private String flightNumber;

    private LocalDate journeyDate;

    private LocalDateTime bookingDate;

    private Integer passengerCount;

    private Double totalFare;

    private String bookingStatus;

    private List<String> seatNumbers;

    private String sourceAirport;

    private String destinationAirport;

}
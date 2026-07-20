package com.example.flight_booking_system.dto.ticket;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TicketResponse {

    private Long ticketId;

    private String ticketNumber;

    private String pnr;

    private String bookingReference;

    private String airlineName;

    private String flightNumber;

    private String sourceAirport;

    private String destinationAirport;

    private LocalDate journeyDate;

    private LocalDateTime issueDate;

    private List<String> passengerNames;

    private List<String> seatNumbers;

    private Double totalFare;

    private String ticketStatus;

}
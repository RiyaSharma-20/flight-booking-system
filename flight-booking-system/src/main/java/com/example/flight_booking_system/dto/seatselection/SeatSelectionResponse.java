package com.example.flight_booking_system.dto.seatselection;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SeatSelectionResponse {

    private Long flightDateId;

    private String flightNumber;

    private String airlineName;

    private List<String> selectedSeats;

    private LocalDateTime selectionTime;

}
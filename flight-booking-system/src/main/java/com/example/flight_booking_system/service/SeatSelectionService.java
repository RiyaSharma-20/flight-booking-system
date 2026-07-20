package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.seatselection.SeatSelectionRequest;
import com.example.flight_booking_system.dto.seatselection.SeatSelectionResponse;

public interface SeatSelectionService {

    SeatSelectionResponse selectSeats(SeatSelectionRequest request);

    List<String> getBookedSeats(Long flightDateId);

    

}
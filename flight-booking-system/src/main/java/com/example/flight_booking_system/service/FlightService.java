package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.flight.FlightRequest;
import com.example.flight_booking_system.dto.flight.FlightResponse;

public interface FlightService {

    FlightResponse addFlight(FlightRequest flightRequest);

    List<FlightResponse> getAllFlights();

    FlightResponse getFlightById(Long flightId);

    FlightResponse updateFlight(Long flightId, FlightRequest flightRequest);

    void deleteFlight(Long flightId);

}
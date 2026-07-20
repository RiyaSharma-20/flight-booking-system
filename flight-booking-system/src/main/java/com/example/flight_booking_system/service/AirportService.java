package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.airport.AirportRequest;
import com.example.flight_booking_system.dto.airport.AirportResponse;

public interface AirportService {

    AirportResponse addAirport(AirportRequest airportRequest);

    List<AirportResponse> getAllAirports();

    AirportResponse getAirportById(Long airportId);

    AirportResponse updateAirport(Long airportId, AirportRequest airportRequest);

    void deleteAirport(Long airportId);

}
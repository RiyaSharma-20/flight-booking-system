package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.search.FlightSearchRequest;
import com.example.flight_booking_system.dto.search.FlightSearchResponse;

public interface FlightSearchService {

    List<FlightSearchResponse> searchFlights(FlightSearchRequest request);

}
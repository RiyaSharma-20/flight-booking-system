package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.flightdate.FlightDateRequest;
import com.example.flight_booking_system.dto.flightdate.FlightDateResponse;

public interface FlightDateService {

    FlightDateResponse addFlightDate(FlightDateRequest request);

    List<FlightDateResponse> getAllFlightDates();

    FlightDateResponse getFlightDateById(Long flightDateId);

    FlightDateResponse updateFlightDate(Long flightDateId,
                                        FlightDateRequest request);

    void deleteFlightDate(Long flightDateId);

}

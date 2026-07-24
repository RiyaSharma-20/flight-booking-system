package com.example.flight_booking_system.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.search.FlightSearchRequest;
import com.example.flight_booking_system.dto.search.FlightSearchResponse;
import com.example.flight_booking_system.entity.FlightDate;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.service.FlightSearchService;

@Service
public class FlightSearchServiceImpl implements FlightSearchService {

    @Autowired
    private FlightDateRepository flightDateRepository;

    @Override
    public List<FlightSearchResponse> searchFlights(FlightSearchRequest request) {
        System.out.println("Inside searchFlights()");
    System.out.println("Source: " + request.getSourceAirportId());
    System.out.println("Destination: " + request.getDestinationAirportId());
    System.out.println("Journey Date: " + request.getJourneyDate());
        if (request.getSourceAirportId().equals(request.getDestinationAirportId())) {

        throw new BadRequestException(
                "Source and Destination airports cannot be the same.");

        }

        List<FlightDate> flightDates =
                flightDateRepository
                        .findByFlight_SourceAirport_AirportIdAndFlight_DestinationAirport_AirportIdAndJourneyDate(
                                request.getSourceAirportId(),
                                request.getDestinationAirportId(),
                                request.getJourneyDate()
                        );

        List<FlightSearchResponse> responseList = new ArrayList<>();

        for (FlightDate flightDate : flightDates) {
        
        //  // Skip sold out flights
        // if ("SOLD_OUT".equalsIgnoreCase(flightDate.getStatus())
        //         || flightDate.getAvailableSeats() <= 0) {
        //     continue;
        // }

            FlightSearchResponse response = new FlightSearchResponse();

            response.setFlightId(
                    flightDate.getFlight().getFlightId());

            response.setFlightDateId(
                    flightDate.getFlightDateId());

            response.setAirlineName(
                    flightDate.getFlight().getAirlineName());

            response.setFlightNumber(
                    flightDate.getFlight().getFlightNumber());

            response.setSourceAirport(
                    flightDate.getFlight()
                            .getSourceAirport()
                            .getCity()
                            + " (" +
                            flightDate.getFlight()
                                    .getSourceAirport()
                                    .getAirportCode()
                            + ")");

            response.setDestinationAirport(
                    flightDate.getFlight()
                            .getDestinationAirport()
                            .getCity()
                            + " (" +
                            flightDate.getFlight()
                                    .getDestinationAirport()
                                    .getAirportCode()
                            + ")");

            response.setDepartureTime(
                    flightDate.getFlight()
                            .getDepartureTime());

            response.setArrivalTime(
                    flightDate.getFlight()
                            .getArrivalTime());

            response.setDuration(
                    flightDate.getFlight()
                            .getDuration());

            response.setJourneyDate(
                    flightDate.getJourneyDate());

            response.setFare(
                    flightDate.getFare());

            response.setAvailableSeats(
                    flightDate.getAvailableSeats());

            response.setTotalSeats(
                    flightDate.getFlight()
                            .getTotalSeats());

            response.setStatus(
                    flightDate.getStatus());

            responseList.add(response);

        }

        return responseList;

    }

}
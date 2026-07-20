package com.example.flight_booking_system.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.flightdate.FlightDateRequest;
import com.example.flight_booking_system.dto.flightdate.FlightDateResponse;
import com.example.flight_booking_system.entity.Flight;
import com.example.flight_booking_system.entity.FlightDate;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.repository.FlightRepository;
import com.example.flight_booking_system.service.FlightDateService;



@Service
public class FlightDateServiceImpl implements FlightDateService {

    @Autowired
    private FlightDateRepository flightDateRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public FlightDateResponse addFlightDate(FlightDateRequest request) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight not found."));

        if (flightDateRepository.existsByFlightFlightIdAndJourneyDate(
                request.getFlightId(),
                request.getJourneyDate())) {

            throw new BadRequestException(
                    "Flight already exists for this journey date.");
        }

        if (request.getAvailableSeats() > flight.getTotalSeats()) {
            throw new BadRequestException(
                    "Available seats cannot exceed total seats.");
        }

        FlightDate flightDate = new FlightDate();

        flightDate.setFlight(flight);
        flightDate.setJourneyDate(request.getJourneyDate());
        flightDate.setFare(request.getFare());
        flightDate.setAvailableSeats(request.getAvailableSeats());
        flightDate.setStatus(request.getStatus());

        FlightDate savedFlightDate = flightDateRepository.save(flightDate);

        return mapToResponse(savedFlightDate);
    }

    @Override
    public List<FlightDateResponse> getAllFlightDates() {

        List<FlightDate> list = flightDateRepository.findAll();

        List<FlightDateResponse> responseList = new ArrayList<>();

        for (FlightDate flightDate : list) {

            responseList.add(mapToResponse(flightDate));

        }

        return responseList;
    }

    @Override
    public FlightDateResponse getFlightDateById(Long flightDateId) {

        FlightDate flightDate = flightDateRepository.findById(flightDateId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Flight Date not found."));

        return mapToResponse(flightDate);
    }

    @Override
    public FlightDateResponse updateFlightDate(Long flightDateId,
                                               FlightDateRequest request) {

        FlightDate flightDate = flightDateRepository.findById(flightDateId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Flight Date not found."));

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight not found."));

        if (request.getAvailableSeats() > flight.getTotalSeats()) {

            throw new BadRequestException(
                    "Available seats cannot exceed total seats.");

        }

        flightDate.setFlight(flight);
        flightDate.setJourneyDate(request.getJourneyDate());
        flightDate.setFare(request.getFare());
        flightDate.setAvailableSeats(request.getAvailableSeats());
        flightDate.setStatus(request.getStatus());

        FlightDate updated = flightDateRepository.save(flightDate);

        return mapToResponse(updated);
    }

    @Override
    public void deleteFlightDate(Long flightDateId) {

        FlightDate flightDate = flightDateRepository.findById(flightDateId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Flight Date not found."));

        flightDateRepository.delete(flightDate);
    }

    /**
     * Entity → DTO
     */
    private FlightDateResponse mapToResponse(FlightDate flightDate) {

    FlightDateResponse response = new FlightDateResponse();

    response.setFlightDateId(flightDate.getFlightDateId());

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
                    .getAirportCode() + ")");

    response.setDestinationAirport(
            flightDate.getFlight()
                    .getDestinationAirport()
                    .getCity()
            + " (" +
            flightDate.getFlight()
                    .getDestinationAirport()
                    .getAirportCode() + ")");

    response.setJourneyDate(flightDate.getJourneyDate());

    response.setFare(flightDate.getFare());

    response.setAvailableSeats(flightDate.getAvailableSeats());

    response.setStatus(flightDate.getStatus());

    return response;
}

}
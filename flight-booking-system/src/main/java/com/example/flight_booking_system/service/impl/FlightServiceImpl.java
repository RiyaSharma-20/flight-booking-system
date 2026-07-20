package com.example.flight_booking_system.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.flight.FlightRequest;
import com.example.flight_booking_system.dto.flight.FlightResponse;
import com.example.flight_booking_system.entity.Airport;
import com.example.flight_booking_system.entity.Flight;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.AirportRepository;
import com.example.flight_booking_system.repository.FlightRepository;
import com.example.flight_booking_system.service.FlightService;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private AirportRepository airportRepository;

    @Override
    public FlightResponse addFlight(FlightRequest request) {

        if (flightRepository.existsByFlightNumber(request.getFlightNumber())) {
            throw new BadRequestException("Flight Number already exists.");
        }

        Airport sourceAirport = airportRepository.findById(request.getSourceAirportId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Source Airport not found."));

        Airport destinationAirport = airportRepository.findById(request.getDestinationAirportId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Destination Airport not found."));

        Flight flight = new Flight();

        flight.setAirlineName(request.getAirlineName());
        flight.setFlightNumber(request.getFlightNumber());
        flight.setSourceAirport(sourceAirport);
        flight.setDestinationAirport(destinationAirport);
        flight.setDepartureTime(request.getDepartureTime());
        flight.setArrivalTime(request.getArrivalTime());
        flight.setDuration(request.getDuration());
        // flight.setPrice(request.getPrice());
        flight.setTotalSeats(request.getTotalSeats());
        // flight.setAvailableSeats(request.getAvailableSeats());
        // flight.setFlightStatus(request.getFlightStatus());

        Flight savedFlight = flightRepository.save(flight);

        return mapToResponse(savedFlight);
    }

    @Override
    public List<FlightResponse> getAllFlights() {

        List<Flight> flights = flightRepository.findAll();

        List<FlightResponse> responseList = new ArrayList<>();

        for (Flight flight : flights) {
            responseList.add(mapToResponse(flight));
        }

        return responseList;
    }

    @Override
    public FlightResponse getFlightById(Long flightId) {

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight not found with ID : " + flightId));

        return mapToResponse(flight);
    }

    @Override
    public FlightResponse updateFlight(Long flightId, FlightRequest request) {

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight not found with ID : " + flightId));

        Airport sourceAirport = airportRepository.findById(request.getSourceAirportId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Source Airport not found."));

        Airport destinationAirport = airportRepository.findById(request.getDestinationAirportId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Destination Airport not found."));

        flight.setAirlineName(request.getAirlineName());
        flight.setFlightNumber(request.getFlightNumber());
        flight.setSourceAirport(sourceAirport);
        flight.setDestinationAirport(destinationAirport);
        flight.setDepartureTime(request.getDepartureTime());
        flight.setArrivalTime(request.getArrivalTime());
        flight.setDuration(request.getDuration());
        // flight.setPrice(request.getPrice());
        flight.setTotalSeats(request.getTotalSeats());
        // flight.setAvailableSeats(request.getAvailableSeats());
        // flight.setFlightStatus(request.getFlightStatus());

        Flight updatedFlight = flightRepository.save(flight);

        return mapToResponse(updatedFlight);
    }

    @Override
    public void deleteFlight(Long flightId) {

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Flight not found with ID : " + flightId));

        flightRepository.delete(flight);
    }

    /**
     * Convert Entity to Response DTO
     */
    private FlightResponse mapToResponse(Flight flight) {

        FlightResponse response = new FlightResponse();

        response.setFlightId(flight.getFlightId());
        response.setAirlineName(flight.getAirlineName());
        response.setFlightNumber(flight.getFlightNumber());

        response.setSourceAirport(
                flight.getSourceAirport().getCity() +
                        " (" + flight.getSourceAirport().getAirportCode() + ")");

        response.setDestinationAirport(
                flight.getDestinationAirport().getCity() +
                        " (" + flight.getDestinationAirport().getAirportCode() + ")");

        response.setDepartureTime(flight.getDepartureTime());
        response.setArrivalTime(flight.getArrivalTime());
        response.setDuration(flight.getDuration());
        // response.setPrice(flight.getPrice());
        response.setTotalSeats(flight.getTotalSeats());
        // response.setAvailableSeats(flight.getAvailableSeats());
        // response.setFlightStatus(flight.getFlightStatus());

        return response;
    }
}
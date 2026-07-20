package com.example.flight_booking_system.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.airport.AirportRequest;
import com.example.flight_booking_system.dto.airport.AirportResponse;
import com.example.flight_booking_system.entity.Airport;
import com.example.flight_booking_system.exception.BadRequestException;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.AirportRepository;
import com.example.flight_booking_system.service.AirportService;

@Service
public class AirportServiceImpl implements AirportService {

    @Autowired
    private AirportRepository airportRepository;

    @Override
    public AirportResponse addAirport(AirportRequest airportRequest) {

        if (airportRepository.existsByAirportCode(airportRequest.getAirportCode())) {
            throw new BadRequestException("Airport Code already exists.");
        }

        Airport airport = new Airport();

        airport.setAirportName(airportRequest.getAirportName());
        airport.setCity(airportRequest.getCity());
        airport.setCountry(airportRequest.getCountry());
        airport.setAirportCode(airportRequest.getAirportCode());

        Airport savedAirport = airportRepository.save(airport);

        return mapToResponse(savedAirport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {

        List<Airport> airports = airportRepository.findAll();

        List<AirportResponse> responseList = new ArrayList<>();

        for (Airport airport : airports) {
            responseList.add(mapToResponse(airport));
        }

        return responseList;
    }

    @Override
    public AirportResponse getAirportById(Long airportId) {

        Airport airport = airportRepository.findById(airportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Airport not found with id : " + airportId));

        return mapToResponse(airport);
    }

    @Override
    public AirportResponse updateAirport(Long airportId,
                                         AirportRequest airportRequest) {

        Airport airport = airportRepository.findById(airportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Airport not found with id : " + airportId));

        airport.setAirportName(airportRequest.getAirportName());
        airport.setCity(airportRequest.getCity());
        airport.setCountry(airportRequest.getCountry());
        airport.setAirportCode(airportRequest.getAirportCode());

        Airport updatedAirport = airportRepository.save(airport);

        return mapToResponse(updatedAirport);
    }

    @Override
    public void deleteAirport(Long airportId) {

        Airport airport = airportRepository.findById(airportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Airport not found with id : " + airportId));

        airportRepository.delete(airport);
    }

    /**
     * Entity → DTO Mapping
     */
    private AirportResponse mapToResponse(Airport airport) {

        AirportResponse response = new AirportResponse();

        response.setAirportId(airport.getAirportId());
        response.setAirportName(airport.getAirportName());
        response.setCity(airport.getCity());
        response.setCountry(airport.getCountry());
        response.setAirportCode(airport.getAirportCode());

        return response;
    }

}
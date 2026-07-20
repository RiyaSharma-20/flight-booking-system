package com.example.flight_booking_system.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.flight_booking_system.entity.FlightDate;

@Repository
public interface FlightDateRepository extends JpaRepository<FlightDate, Long> {

    Optional<FlightDate> findByFlightFlightIdAndJourneyDate(Long flightId,
                                                           LocalDate journeyDate);

    boolean existsByFlightFlightIdAndJourneyDate(Long flightId,
                                                 LocalDate journeyDate);

        List<FlightDate> findByFlight_SourceAirport_AirportIdAndFlight_DestinationAirport_AirportIdAndJourneyDateAndStatusIgnoreCase(
        Long sourceAirportId,
        Long destinationAirportId,
        LocalDate journeyDate,
        String status);

}

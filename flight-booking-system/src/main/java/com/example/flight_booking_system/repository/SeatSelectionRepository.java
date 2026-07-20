package com.example.flight_booking_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.flight_booking_system.entity.SeatSelection;

@Repository
public interface SeatSelectionRepository
        extends JpaRepository<SeatSelection, Long> {

    List<SeatSelection> findByFlightDateFlightDateId(Long flightDateId);

    Optional<SeatSelection> findByFlightDateFlightDateIdAndSeatNumber(
            Long flightDateId,
            String seatNumber);

    boolean existsByFlightDateFlightDateIdAndSeatNumber(
            Long flightDateId,
            String seatNumber);
    void deleteByFlightDateFlightDateIdAndSeatNumber(
        Long flightDateId,
        String seatNumber);

}
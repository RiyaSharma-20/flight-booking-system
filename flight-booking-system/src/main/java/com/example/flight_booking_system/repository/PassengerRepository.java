package com.example.flight_booking_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.flight_booking_system.entity.Passenger;

@Repository
public interface PassengerRepository
        extends JpaRepository<Passenger, Long> {

    List<Passenger> findByBookingBookingId(Long bookingId);

}
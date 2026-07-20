package com.example.flight_booking_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.flight_booking_system.entity.AdditionalService;

@Repository
public interface AdditionalServiceRepository
        extends JpaRepository<AdditionalService, Long> {

    List<AdditionalService> findByBookingBookingId(Long bookingId);

}
package com.example.flight_booking_system.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.flight_booking_system.entity.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTicketNumber(String ticketNumber);

    Optional<Ticket> findByPnr(String pnr);

    Optional<Ticket> findByBookingBookingId(Long bookingId);

    boolean existsByPnr(String pnr);

    boolean existsByTicketNumber(String ticketNumber);

}
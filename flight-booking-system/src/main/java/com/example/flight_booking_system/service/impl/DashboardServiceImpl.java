package com.example.flight_booking_system.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.dashboard.DashboardResponse;
import com.example.flight_booking_system.entity.Booking;
import com.example.flight_booking_system.repository.AdditionalServiceRepository;
import com.example.flight_booking_system.repository.AirportRepository;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.repository.FlightRepository;
import com.example.flight_booking_system.repository.TicketRepository;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AirportRepository airportRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private FlightDateRepository flightDateRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private AdditionalServiceRepository additionalServiceRepository;

    @Override
    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalUsers(userRepository.count());

        response.setTotalAirports(airportRepository.count());

        response.setTotalFlights(flightRepository.count());

        response.setTotalFlightDates(flightDateRepository.count());

        response.setTotalBookings(bookingRepository.count());

        response.setTotalTickets(ticketRepository.count());

        response.setTotalAdditionalServices(
                additionalServiceRepository.count());

        Double revenue = 0.0;

        for (Booking booking : bookingRepository.findAll()) {
            revenue += booking.getTotalFare();
        }

        response.setTotalRevenue(revenue);

        return response;
    }
}
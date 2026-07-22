package com.example.flight_booking_system.service.impl;
 
import org.springframework.stereotype.Service;
 
import com.example.flight_booking_system.dto.admin.AdminDashboardResponse;
import com.example.flight_booking_system.enums.BookingStatus;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.repository.FlightDateRepository;
import com.example.flight_booking_system.repository.FlightRepository;
import com.example.flight_booking_system.repository.TicketRepository;
import com.example.flight_booking_system.repository.UserRepository;
import com.example.flight_booking_system.service.AdminService;
 
@Service
public class AdminServiceImpl implements AdminService {
 
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;
    private final FlightDateRepository flightDateRepository;
    private final BookingRepository bookingRepository;
    private final TicketRepository ticketRepository;
 
    public AdminServiceImpl(
            UserRepository userRepository,
            FlightRepository flightRepository,
            FlightDateRepository flightDateRepository,
            BookingRepository bookingRepository,
            TicketRepository ticketRepository) {
 
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
        this.flightDateRepository = flightDateRepository;
        this.bookingRepository = bookingRepository;
        this.ticketRepository = ticketRepository;
    }
 
    @Override
    public AdminDashboardResponse getDashboard() {
 
        AdminDashboardResponse response = new AdminDashboardResponse();
 
        response.setTotalUsers(userRepository.count());
 
        response.setTotalFlights(flightRepository.count());
 
        response.setTotalFlightDates(flightDateRepository.count());
 
        response.setTotalBookings(bookingRepository.count());
 
        response.setTotalTickets(ticketRepository.count());
 
        // Temporary revenue calculation
        Double totalRevenue = bookingRepository.findAll()
                .stream()
                .filter(b -> b.getBookingStatus() == BookingStatus.CONFIRMED)
                .mapToDouble(b -> b.getTotalFare())
                .sum();
 
        response.setTotalRevenue(totalRevenue);
 
        // Temporary active flights
        response.setActiveFlights(flightRepository.count());
 
        return response;
    }
}
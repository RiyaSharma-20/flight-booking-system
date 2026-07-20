package com.example.flight_booking_system.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceRequest;
import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceResponse;
import com.example.flight_booking_system.entity.AdditionalService;
import com.example.flight_booking_system.entity.Booking;
import com.example.flight_booking_system.enums.ServiceType;
import com.example.flight_booking_system.exception.ResourceNotFoundException;
import com.example.flight_booking_system.repository.AdditionalServiceRepository;
import com.example.flight_booking_system.repository.BookingRepository;
import com.example.flight_booking_system.service.AdditionalServiceService;

@Service
public class AdditionalServiceServiceImpl
        implements AdditionalServiceService {

    @Autowired
    private AdditionalServiceRepository additionalServiceRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public AdditionalServiceResponse addService(
            AdditionalServiceRequest request) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found."));

        Double price = getServicePrice(request.getServiceType());

        AdditionalService service = new AdditionalService();

        service.setBooking(booking);

        service.setServiceType(request.getServiceType());

        service.setPrice(price);

        service.setQuantity(request.getQuantity());

        service.setTotalPrice(price * request.getQuantity());

        service = additionalServiceRepository.save(service);

        return mapToResponse(service);

    }

    @Override
    public List<AdditionalServiceResponse> getServicesByBooking(
            Long bookingId) {

        List<AdditionalService> services =
                additionalServiceRepository
                        .findByBookingBookingId(bookingId);

        List<AdditionalServiceResponse> responseList =
                new ArrayList<>();

        for (AdditionalService service : services) {

            responseList.add(mapToResponse(service));

        }

        return responseList;

    }

    @Override
    public void deleteService(Long serviceId) {

        AdditionalService service =
                additionalServiceRepository.findById(serviceId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Additional Service not found."));

        additionalServiceRepository.delete(service);

    }

    // ================= Helper Methods =================

    private Double getServicePrice(ServiceType serviceType) {

        switch (serviceType) {

            case MEAL:
                return 350.0;

            case EXTRA_BAGGAGE:
                return 1000.0;

            case PRIORITY_BOARDING:
                return 800.0;

            case LOUNGE_ACCESS:
                return 1500.0;

            case WHEELCHAIR:
                return 0.0;

            case TRAVEL_INSURANCE:
                return 500.0;

            default:
                return 0.0;

        }

    }

    private AdditionalServiceResponse mapToResponse(
            AdditionalService service) {

        AdditionalServiceResponse response =
                new AdditionalServiceResponse();

        response.setServiceId(service.getServiceId());

        response.setBookingReference(
                service.getBooking().getBookingReference());

        response.setServiceType(service.getServiceType());

        response.setPrice(service.getPrice());

        response.setQuantity(service.getQuantity());

        response.setTotalPrice(service.getTotalPrice());

        return response;

    }

}
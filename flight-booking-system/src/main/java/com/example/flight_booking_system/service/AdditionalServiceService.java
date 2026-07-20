package com.example.flight_booking_system.service;

import java.util.List;

import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceRequest;
import com.example.flight_booking_system.dto.additionalservice.AdditionalServiceResponse;

public interface AdditionalServiceService {

    AdditionalServiceResponse addService(AdditionalServiceRequest request);

    List<AdditionalServiceResponse> getServicesByBooking(Long bookingId);

    void deleteService(Long serviceId);

}
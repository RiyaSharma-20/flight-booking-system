package com.example.flight_booking_system.dto.additionalservice;

import com.example.flight_booking_system.enums.ServiceType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AdditionalServiceResponse {

    private Long serviceId;

    private String bookingReference;

    private ServiceType serviceType;

    private Double price;

    private Integer quantity;

    private Double totalPrice;

}
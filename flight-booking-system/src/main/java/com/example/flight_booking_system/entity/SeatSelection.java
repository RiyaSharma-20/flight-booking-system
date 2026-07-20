package com.example.flight_booking_system.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "seat_selections",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"flight_date_id", "seat_number"})
    }
)
@Getter
@Setter
@NoArgsConstructor
public class SeatSelection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatSelectionId;

    @ManyToOne
    @JoinColumn(name = "flight_date_id", nullable = false)
    private FlightDate flightDate;

    @NotBlank(message = "Seat Number is required")
    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private LocalDateTime selectionTime;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    

    @PrePersist
    public void prePersist() {
        this.selectionTime = LocalDateTime.now();
    }

}
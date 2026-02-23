package com.hotel.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Entity@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "rooms")
public class HotelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    private String customerName;
    private String roomType;
    private int numberOfNights;
    private int pricePerNight;
    private boolean confirmed;

}

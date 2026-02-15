package com.hrs.reservation_service.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationDto {

    private String customerId;
    private String hotelId;
    private int rooms;
    private String city;
    private LocalDate checkIn;
    private LocalDate checkOut;
}

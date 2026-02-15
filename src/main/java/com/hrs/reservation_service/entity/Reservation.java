package com.hrs.reservation_service.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Document(collection = "reservations")
@Builder
public class Reservation {
    @Id
    private String reservationId;
    private String customerId;
    private String hotelId;
    private int rooms;
    private String status;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private BigDecimal amount;
    private String city;
}

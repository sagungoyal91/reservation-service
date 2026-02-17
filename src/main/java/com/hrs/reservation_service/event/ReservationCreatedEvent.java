package com.hrs.reservation_service.event;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ReservationCreatedEvent {

    private String reservationId;
    private String customerId;
    private String hotelId;
    private int rooms;
    private BigDecimal amount;
}


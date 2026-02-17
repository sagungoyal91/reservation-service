package com.hrs.reservation_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentSuccessEvent {
    private String reservationId;
    private String customerId;
    private String hotelId;
    private int rooms;
    private BigDecimal amount;
}


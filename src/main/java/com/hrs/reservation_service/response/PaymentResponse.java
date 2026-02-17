package com.hrs.reservation_service.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentResponse {

    private String id;
    private String reservationId;
    private String status;
    private BigDecimal amount;
}

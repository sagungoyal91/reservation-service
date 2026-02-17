package com.hrs.reservation_service.client;

import com.hrs.reservation_service.response.PaymentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class PaymentClient {

    @Autowired
    private WebClient webClient;

    public PaymentResponse process(String customerId, BigDecimal amount, String reservationId, String method) {

        return webClient.post()
                .uri("http://localhost:8083/api/v1/payment/process")
                .bodyValue(Map.of(
                        "customerId", customerId,
                        "reservationId", reservationId,
                        "amount", amount,
                        "method", method))
                .retrieve()
                .bodyToMono(PaymentResponse.class)
                .block();
    }
}


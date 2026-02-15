package com.hrs.reservation_service.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class PaymentClient {

    @Autowired
    private WebClient webClient;

    public boolean charge(String customerId, BigDecimal amount) {

        return Boolean.TRUE.equals(webClient.post()
                .uri("http://localhost:8084/payments/charge")
                .bodyValue(Map.of(
                        "customerId", customerId,
                        "amount", amount))
                .retrieve()
                .bodyToMono(Boolean.class)
                .block());
    }
}


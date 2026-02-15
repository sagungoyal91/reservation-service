package com.hrs.reservation_service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Slf4j
@Service
public class HotelClient {

    @Autowired
    private  WebClient webClient;

    public boolean reserveRooms(String hotelId, int rooms) {
log.info("in Hotel CLient Service");
        return Boolean.TRUE.equals(webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/{id}/reserve")
                        .queryParam("rooms", rooms)
                        .build(hotelId))
                .retrieve()
                .bodyToMono(Boolean.class)
                .block());
    }
}


package com.hrs.reservation_service.controller;

import com.hrs.reservation_service.dto.ReservationDto;
import com.hrs.reservation_service.entity.Reservation;
import com.hrs.reservation_service.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    @Autowired
    private ReservationService service;

    @PostMapping
    public Reservation createReservation(
            @RequestBody ReservationDto req) {
        log.info("Reservation Creation request received");
        return service.createReservation(req);
    }

    @GetMapping("/{id}")
    public Reservation getReservationData(@PathVariable String id) {
        return service.getReservationData(id);
    }
}

package com.hrs.reservation_service.service;

import com.hrs.reservation_service.client.HotelClient;
import com.hrs.reservation_service.client.PaymentClient;
import com.hrs.reservation_service.dto.ReservationDto;
import com.hrs.reservation_service.entity.Reservation;
import com.hrs.reservation_service.repo.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class ReservationService {

    @Autowired
    private  ReservationRepository repo;
    @Autowired
    private  HotelClient hotelClient;
    @Autowired
    private  PaymentClient paymentClient;

    public Reservation createReservation(ReservationDto req) {

        Reservation r = Reservation.builder()
                .customerId(req.getCustomerId())
                .hotelId(req.getHotelId())
                .rooms(req.getRooms())
                .checkInDate(req.getCheckIn())
                .checkOutDate(req.getCheckOut())
                .amount(BigDecimal.valueOf(5000))
                .city(req.getCity())
                .status("INIT")
                .build();

        r = repo.save(r);
log.info("INIT status saved");
        try {

            boolean isHotelReserved =
                    hotelClient.reserveRooms(
                            r.getHotelId(),
                            r.getRooms());
            log.info("isHotelReserved{}", isHotelReserved);
            if (!isHotelReserved) {
                log.info("Reservation Status -Failed");
                throw new RuntimeException("Hotel failed");
            }
            log.info("Reservation Status -Reserved");
            r.setStatus("HOTEL_RESERVED");
            repo.save(r);

            boolean paid = true;
                  /*  paymentClient.charge(
                            r.getCustomerId(),
                            r.getAmount());*/
            log.info("{}paid", paid);
            if (!paid) {
                log.info("Reservation Status -Payment Failed");
                throw new RuntimeException("Payment failed");
            }
            log.info("Reservation Status -COnfirmed");
            r.setStatus("CONFIRMED");
            repo.save(r);

        }
        catch (Exception ex) {

            log.error("Reservation failed {}", r.getReservationId());
            r.setStatus("FAILED");
            repo.save(r);
            throw new RuntimeException(ex);
        }

        return r;
    }

    public Reservation getReservationData(String id) {
        log.info("reservation id is: {}", id);
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Reservation not found: " + id));
    }
}

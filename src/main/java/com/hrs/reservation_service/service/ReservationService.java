package com.hrs.reservation_service.service;

import com.hrs.reservation_service.client.HotelClient;
import com.hrs.reservation_service.client.PaymentClient;
import com.hrs.reservation_service.dto.ReservationDto;
import com.hrs.reservation_service.entity.Reservation;
import com.hrs.reservation_service.event.PaymentFailedEvent;
import com.hrs.reservation_service.event.PaymentSuccessEvent;
import com.hrs.reservation_service.producer.ReservationEventProducer;
import com.hrs.reservation_service.repo.ReservationRepository;
import com.hrs.reservation_service.response.PaymentResponse;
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
    @Autowired
   private ReservationEventProducer reservationEventProducer;

    public Reservation createReservation(ReservationDto req) {

        Reservation reservation = Reservation.builder()
                .customerId(req.getCustomerId())
                .hotelId(req.getHotelId())
                .rooms(req.getRooms())
                .checkInDate(req.getCheckIn())
                .checkOutDate(req.getCheckOut())
                .amount(BigDecimal.valueOf(5000))
                .city(req.getCity())
                .status("INIT")
                .build();

        reservation = repo.save(reservation);
        log.info("INIT status saved");
        try {

            boolean isHotelReserved =
                    hotelClient.reserveRooms(
                            reservation.getHotelId(),
                            reservation.getRooms());
            log.info("isHotelReserved{}", isHotelReserved);
            if (!isHotelReserved) {
                log.info("Reservation Status -Failed");
                throw new RuntimeException("Hotel failed");
            }
            log.info("Reservation Status -Reserved");
            reservation.setStatus("HOTEL_RESERVED");
            repo.save(reservation);

            PaymentResponse paymentResponse =
                  paymentClient.process(
                            reservation.getCustomerId(),
                            reservation.getAmount(),
                          reservation.getReservationId(),
                          "UPI");
            log.info("{}paid", paymentResponse);
            if (!"SUCCESS".equals(paymentResponse.getStatus())) {
                throw new RuntimeException("Payment failed");
            }
            log.info("Reservation Status -COnfirmed");
            reservation.setStatus("CONFIRMED");

            reservation = repo.save(reservation);
            reservationEventProducer.sendPaymentSuccess(
                    new PaymentSuccessEvent(
                            reservation.getReservationId(),
                            reservation.getCustomerId(),
                            reservation.getHotelId(),
                            reservation.getRooms(),
                            reservation.getAmount()
                    ));
            reservationEventProducer.publish(reservation);
            return reservation;

        }
        catch (Exception ex) {

            log.error("Reservation failed {}", reservation.getReservationId());
            reservation.setStatus("FAILED");
            repo.save(reservation);
            reservationEventProducer.sendPaymentFailed(
                    new PaymentFailedEvent(
                            reservation.getReservationId(),
                            reservation.getCustomerId(),
                            reservation.getHotelId(),
                            reservation.getRooms(),
                            reservation.getAmount()
                    )
            );
            throw new RuntimeException(ex);
        }

    }

    public Reservation getReservationData(String id) {
        log.info("reservation id is: {}", id);
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Reservation not found: " + id));
    }
}

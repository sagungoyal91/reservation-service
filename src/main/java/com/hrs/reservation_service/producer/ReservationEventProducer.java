package com.hrs.reservation_service.producer;

import com.hrs.reservation_service.event.PaymentFailedEvent;
import com.hrs.reservation_service.event.PaymentSuccessEvent;
import com.hrs.reservation_service.event.ReservationCreatedEvent;
import com.hrs.reservation_service.entity.Reservation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservationEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "reservation-created";

    public void publish(Reservation reservation) {

        ReservationCreatedEvent event =
                ReservationCreatedEvent.builder()
                        .reservationId(reservation.getReservationId())
                        .customerId(reservation.getCustomerId())
                        .hotelId(reservation.getHotelId())
                        .rooms(reservation.getRooms())
                        .amount(reservation.getAmount())
                        .build();

        kafkaTemplate.send(TOPIC, event);
        log.info("Kafka event sent: {}", event);
    }
    public void sendPaymentSuccess(PaymentSuccessEvent event) {
        kafkaTemplate.send("payment-success", event);
    }

    public void sendPaymentFailed(PaymentFailedEvent event) {
        kafkaTemplate.send("payment-failed", event);
    }
}


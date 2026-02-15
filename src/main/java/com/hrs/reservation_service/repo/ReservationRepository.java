package com.hrs.reservation_service.repo;

import com.hrs.reservation_service.entity.Reservation;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReservationRepository extends MongoRepository<Reservation, String> {
}

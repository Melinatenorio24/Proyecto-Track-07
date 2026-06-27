package com.ids.reservation.service;

import com.ids.reservation.kafka.HotelEvent;
import com.ids.reservation.kafka.HotelEventProducer;
import com.ids.reservation.model.Reservation;
import com.ids.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationService {

    private final ReservationRepository repository;
    private final HotelEventProducer producer;

    public ReservationService(ReservationRepository repository, HotelEventProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    @Transactional
    public Reservation createReservation(Reservation r) {
        Reservation saved = repository.save(r);
        if ("CONFIRMADA".equalsIgnoreCase(saved.getEstado())) {
            producer.publishEvent(new HotelEvent(saved.getId(), saved.getRoomId(), saved.getEstado()));
        }
        return saved;
    }

    public Reservation findById(Long id) {
        return repository.findById(id).orElse(null);
    }
}

package com.example.airline.controller;

import com.example.airline.dto.FlightReservation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final KafkaTemplate<String, FlightReservation> kafkaTemplate;
    private final String topicName;

    public ReservationController(KafkaTemplate<String, FlightReservation> kafkaTemplate,
                                 @Value("${app.topic.name}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    @PostMapping
    public ResponseEntity<FlightReservation> createReservation(@RequestBody FlightReservation reservation) {
        if (reservation.getId() == null || reservation.getId().isBlank()) {
            reservation.setId(UUID.randomUUID().toString());
        }
        if (reservation.getTimestamp() == null) {
            reservation.setTimestamp(Instant.now());
        }

        kafkaTemplate.send(topicName, reservation.getId(), reservation);
        return ResponseEntity.ok(reservation);
    }
}


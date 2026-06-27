package com.ids.reservation.kafka;

import com.ids.kafka.HotelEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class HotelEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public HotelEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
                              @Value("${reservation.kafka.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publishEvent(HotelEvent event) {
        kafkaTemplate.send(topic, event);
    }
}

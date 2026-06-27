package com.ids.room.kafka;

import com.ids.kafka.HotelEvent;
import com.ids.room.service.RoomService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class HotelEventConsumer {

    private final RoomService roomService;

    public HotelEventConsumer(RoomService roomService) { this.roomService = roomService; }

    @KafkaListener(topics = "hotel-events", groupId = "room-service-group")
    public void onMessage(HotelEvent event) {
        if (event == null || event.getRoomId() == null) return;
        String status = event.getStatus();
        if ("CONFIRMADA".equalsIgnoreCase(status)) {
            roomService.setAvailability(event.getRoomId(), false);
        } else if ("CANCELADA".equalsIgnoreCase(status)) {
            roomService.setAvailability(event.getRoomId(), true);
        }
    }
}

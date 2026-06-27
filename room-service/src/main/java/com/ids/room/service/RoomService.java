package com.ids.room.service;

import com.ids.room.model.Room;
import com.ids.room.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository repository;

    public RoomService(RoomRepository repository) {
        this.repository = repository;
    }

    public Room create(Room r) {
        return repository.save(r);
    }

    public Room findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Room> findAll() { return repository.findAll(); }

    public Room update(Room r) { return repository.save(r); }

    public void setAvailability(Long roomId, boolean available) {
        repository.findById(roomId).ifPresent(r -> {
            r.setDisponible(available);
            repository.save(r);
        });
    }
}

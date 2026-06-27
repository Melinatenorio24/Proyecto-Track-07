package com.ids.room.controller;

import com.ids.room.model.Room;
import com.ids.room.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Room> create(@Valid @RequestBody Room r) {
        if (r.getNumero() == null || r.getPrecioPorNoche() == null) return ResponseEntity.badRequest().build();
        Room saved = service.create(r);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Room>> list() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Room> get(@PathVariable Long id) {
        Room r = service.findById(id);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }
}

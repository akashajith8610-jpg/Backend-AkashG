package com.examly.springapp.controller;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    @Autowired private RoomService service;

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room room) {
        return new ResponseEntity<>(service.addRoom(room), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        return new ResponseEntity<>(service.getAllRooms(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable int id) {
        return new ResponseEntity<>(service.getRoomById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable int id, @RequestBody Room room) {
        return new ResponseEntity<>(service.updateRoom(id, room), HttpStatus.OK);
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Room>> getRoomsByCategory(@PathVariable String categoryName) {
        return new ResponseEntity<>(service.getRoomsByCategoryName(categoryName), HttpStatus.OK);
    }

    @GetMapping("/number/{roomNumber}")
    public ResponseEntity<?> getRoomByNumber(@PathVariable String roomNumber) {
        List<Room> rooms = service.getRoomsByNumber(roomNumber);
        if(rooms.isEmpty()) {
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No room found with number: " + roomNumber);
        }
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }
}
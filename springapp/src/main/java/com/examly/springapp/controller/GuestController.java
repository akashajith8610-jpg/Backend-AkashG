package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    @Autowired private GuestService service;

    @PostMapping
    public ResponseEntity<Guest> addGuest(@RequestBody Guest guest) {
        return new ResponseEntity<>(service.addGuest(guest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAllGuests() {
        return new ResponseEntity<>(service.getAllGuests(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guest> getGuestById(@PathVariable int id) {
        return new ResponseEntity<>(service.getGuestById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> updateGuest(@PathVariable int id, @RequestBody Guest guest) {
        return new ResponseEntity<>(service.updateGuest(id, guest), HttpStatus.OK);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getGuestByPhone(@PathVariable String phone) {
        List<Guest> guests = service.getGuestsByPhone(phone);
        if(guests.isEmpty()) {
           
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No guest found with phone: " + phone);
        }
        return new ResponseEntity<>(guests, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> getGuestByEmail(@PathVariable String email) {
        return new ResponseEntity<>(service.getGuestsByEmail(email), HttpStatus.OK);
    }
}
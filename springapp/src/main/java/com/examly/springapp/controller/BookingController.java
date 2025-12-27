package com.examly.springapp.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @GetMapping("/{id}")
    public void getById(@PathVariable int id) {}
}
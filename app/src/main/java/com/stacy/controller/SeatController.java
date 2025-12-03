package com.stacy.controller;

import com.stacy.entity.Seat;
import com.stacy.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping("/generate/{hallId}")
    public String generateSeats(@PathVariable Long hallId) {
        seatService.createSeatsForHall(hallId);
        return "Seats generated for hall " + hallId;
    }

    @GetMapping("/hall/{hallId}")
    public List<Seat> getSeatsByHall(@PathVariable Long hallId) {
        return seatService.getSeatsByHall(hallId);
    }
}

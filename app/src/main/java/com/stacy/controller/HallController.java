package com.stacy.controller;

import com.stacy.entity.Hall;
import com.stacy.service.HallService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/halls")
public class HallController {

    private final HallService hallService;

    public HallController(HallService hallService) {
        this.hallService = hallService;
    }

    @PostMapping
    public Hall addHall(@RequestParam String name,
                        @RequestParam int seatsCount,
                        @RequestParam Long filmId) {
        return hallService.addHall(name, seatsCount, filmId);
    }

    @GetMapping
    public List<Hall> getAllHalls() {
        return hallService.getAllHalls();
    }

    @GetMapping("/film/{filmId}")
    public List<Hall> getHallsByFilm(@PathVariable Long filmId) {
        return hallService.getHallsByFilm(filmId);
    }
}

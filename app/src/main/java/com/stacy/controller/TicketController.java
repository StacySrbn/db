package com.stacy.controller;

import com.stacy.entity.Ticket;
import com.stacy.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/buy")
    public Ticket buyTicket(@RequestParam Long userId,
                            @RequestParam Long hallId,
                            @RequestParam Long seatId,
                            @RequestParam Long filmId) {
        return ticketService.buyTicket(userId, hallId, seatId, filmId);
    }

    @GetMapping("/user/{userId}")
    public List<Ticket> getTicketsByUser(@PathVariable Long userId) {
        return ticketService.getTicketsByUser(userId);
    }
}

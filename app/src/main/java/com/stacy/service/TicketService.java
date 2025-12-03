package com.stacy.service;
import com.stacy.entity.*;
import com.stacy.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final HallRepository hallRepository;
    private final SeatRepository seatRepository;
    private final FilmRepository filmRepository;

    public TicketService(TicketRepository ticketRepository,
                         UserRepository userRepository,
                         HallRepository hallRepository,
                         SeatRepository seatRepository,
                         FilmRepository filmRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.hallRepository = hallRepository;
        this.seatRepository = seatRepository;
        this.filmRepository = filmRepository;
    }

    public Ticket buyTicket(Long userId, Long hallId, Long seatId, Long filmId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Hall hall = hallRepository.findById(hallId)
                .orElseThrow(() -> new RuntimeException("Hall not found"));
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new RuntimeException("Seat not found"));
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new RuntimeException("Film not found"));

        if (ticketRepository.findBySeatSeatId(seatId).size() > 0) {
            throw new RuntimeException("Seat already booked");
        }

        Ticket ticket = new Ticket();
        ticket.setUser(user);
        ticket.setHall(hall);
        ticket.setSeat(seat);
        ticket.setFilm(film);
        ticket.setPurchasedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public List<Ticket> getTicketsByUser(Long userId) {
        return ticketRepository.findByUserUserId(userId);
    }
}

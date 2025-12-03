package com.stacy.repository;

import com.stacy.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUserUserId(Long userId);
    List<Ticket> findByHallHallId(Long hallId);
    List<Ticket> findByFilmFilmId(Long filmId);

    List<Ticket> findBySeatSeatId(Long seatId);
}

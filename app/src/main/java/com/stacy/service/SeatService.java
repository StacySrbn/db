package com.stacy.service;

import com.stacy.entity.Hall;
import com.stacy.entity.Seat;
import com.stacy.repository.HallRepository;
import com.stacy.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.IntStream;

@Service
@Transactional
public class SeatService {

    private final SeatRepository seatRepository;
    private final HallRepository hallRepository;

    public SeatService(SeatRepository seatRepository, HallRepository hallRepository) {
        this.seatRepository = seatRepository;
        this.hallRepository = hallRepository;
    }

    public void createSeatsForHall(Long hallId) {
        Hall hall = hallRepository.findById(hallId)
                .orElseThrow(() -> new RuntimeException("Hall not found"));
        IntStream.rangeClosed(1, hall.getSeatsCount()).forEach(i -> {
            Seat seat = new Seat();
            seat.setHall(hall);
            seat.setSeatNumber(i);
            seatRepository.save(seat);
        });
    }

    public List<Seat> getSeatsByHall(Long hallId) {
        return seatRepository.findByHallHallId(hallId);
    }
}

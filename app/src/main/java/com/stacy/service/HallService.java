package com.stacy.service;

import com.stacy.entity.Film;
import com.stacy.entity.Hall;
import com.stacy.repository.FilmRepository;
import com.stacy.repository.HallRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HallService {

    private final HallRepository hallRepository;
    private final FilmRepository filmRepository;

    public HallService(HallRepository hallRepository, FilmRepository filmRepository) {
        this.hallRepository = hallRepository;
        this.filmRepository = filmRepository;
    }

    public Hall addHall(String name, int seatsCount, Long filmId) {
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new RuntimeException("Film not found"));
        Hall hall = new Hall();
        hall.setName(name);
        hall.setSeatsCount(seatsCount);
        hall.setFilm(film);
        return hallRepository.save(hall);
    }

    public List<Hall> getAllHalls() {
        return hallRepository.findAll();
    }

    public List<Hall> getHallsByFilm(Long filmId) {
        return hallRepository.findByFilmFilmId(filmId);
    }
}

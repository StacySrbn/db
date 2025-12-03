package com.stacy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Table(name = "Films")
@Data
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long filmId;

    private String title;

    private int durationMinutes;

    @OneToMany(mappedBy = "film")
    private Set<Hall> halls;

    @OneToMany(mappedBy = "film")
    private Set<Ticket> tickets;

}

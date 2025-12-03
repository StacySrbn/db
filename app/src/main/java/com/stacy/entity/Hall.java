package com.stacy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Table(name = "Halls")
@Data
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hallId;

    private String name;

    private int seatsCount;

    @ManyToOne
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @OneToMany(mappedBy = "hall")
    private Set<Seat> seats;

    @OneToMany(mappedBy = "hall")
    private Set<Ticket> tickets;

}

package com.kenny.lopez.example.examenlopezlp2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pelicula {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String sinopsis;

    @Column(nullable = false)
    private Integer anyoEstreno;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @Column(length = 10)
    private String clasificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "director_id", nullable = false)
    private Director director;
}
package com.kenny.lopez.example.examenlopezlp2.repository;

import com.kenny.lopez.example.examenlopezlp2.entity.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {
}
package com.kenny.lopez.example.examenlopezlp2.repository;

import com.kenny.lopez.example.examenlopezlp2.entity.Pelicula;
import com.kenny.lopez.example.examenlopezlp2.entity.PeliculaGenero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PeliculaGeneroRepository extends JpaRepository<PeliculaGenero, UUID> {
    List<PeliculaGenero> findByPelicula(Pelicula pelicula);
    void deleteByPelicula(Pelicula pelicula);
}
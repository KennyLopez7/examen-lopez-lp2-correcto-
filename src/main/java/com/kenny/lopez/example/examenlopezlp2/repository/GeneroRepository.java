package com.kenny.lopez.example.examenlopezlp2.repository;

import com.kenny.lopez.example.examenlopezlp2.entity.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GeneroRepository extends JpaRepository<Genero, UUID> {
}
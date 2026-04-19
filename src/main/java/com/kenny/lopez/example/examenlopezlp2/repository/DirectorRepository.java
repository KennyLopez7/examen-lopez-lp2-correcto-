package com.kenny.lopez.example.examenlopezlp2.repository;

import com.kenny.lopez.example.examenlopezlp2.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DirectorRepository extends JpaRepository<Director, UUID> {
}
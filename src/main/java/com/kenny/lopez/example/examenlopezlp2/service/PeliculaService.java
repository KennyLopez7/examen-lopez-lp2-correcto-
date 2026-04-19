package com.kenny.lopez.example.examenlopezlp2.service;

import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaConGenerosRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.PeliculaResponseDTO;

import java.util.List;
import java.util.UUID;

public interface PeliculaService {
    List<PeliculaResponseDTO> findAll();
    PeliculaResponseDTO findById(UUID id);
    PeliculaResponseDTO save(PeliculaRequestDTO dto);
    PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto);
    void delete(UUID id);
    PeliculaResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto);
}
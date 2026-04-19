package com.kenny.lopez.example.examenlopezlp2.service;

import com.kenny.lopez.example.examenlopezlp2.dto.request.GeneroRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.GeneroResponseDTO;

import java.util.List;
import java.util.UUID;

public interface GeneroService {
    List<GeneroResponseDTO> findAll();
    GeneroResponseDTO findById(UUID id);
    GeneroResponseDTO save(GeneroRequestDTO dto);
    GeneroResponseDTO update(UUID id, GeneroRequestDTO dto);
    void delete(UUID id);
}
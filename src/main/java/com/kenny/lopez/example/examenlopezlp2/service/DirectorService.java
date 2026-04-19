package com.kenny.lopez.example.examenlopezlp2.service;

import com.kenny.lopez.example.examenlopezlp2.dto.request.DirectorRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.DirectorResponseDTO;

import java.util.List;
import java.util.UUID;

public interface DirectorService {
    List<DirectorResponseDTO> findAll();
    DirectorResponseDTO findById(UUID id);
    DirectorResponseDTO save(DirectorRequestDTO dto);
    DirectorResponseDTO update(UUID id, DirectorRequestDTO dto);
    void delete(UUID id);
}
package com.kenny.lopez.example.examenlopezlp2.service.impl;

import com.kenny.lopez.example.examenlopezlp2.dto.request.DirectorRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.DirectorResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Director;
import com.kenny.lopez.example.examenlopezlp2.mapper.DirectorMapper;
import com.kenny.lopez.example.examenlopezlp2.repository.DirectorRepository;
import com.kenny.lopez.example.examenlopezlp2.service.DirectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DirectorServiceImpl implements DirectorService {

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    @Override
    public List<DirectorResponseDTO> findAll() {
        return directorRepository.findAll()
                .stream()
                .map(directorMapper::toResponseDTO)
                .toList();
    }

    @Override
    public DirectorResponseDTO findById(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));
        return directorMapper.toResponseDTO(director);
    }

    @Override
    public DirectorResponseDTO save(DirectorRequestDTO dto) {
        Director director = directorMapper.toEntity(dto);
        director = directorRepository.save(director);
        return directorMapper.toResponseDTO(director);
    }

    @Override
    public DirectorResponseDTO update(UUID id, DirectorRequestDTO dto) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        director.setNombre(dto.getNombre());
        director.setNacionalidad(dto.getNacionalidad());
        director.setAnyoNacimiento(dto.getAnyoNacimiento());

        director = directorRepository.save(director);
        return directorMapper.toResponseDTO(director);
    }

    @Override
    public void delete(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));
        directorRepository.delete(director);
    }
}
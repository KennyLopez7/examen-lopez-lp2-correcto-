package com.kenny.lopez.example.examenlopezlp2.service.impl;

import com.kenny.lopez.example.examenlopezlp2.dto.request.GeneroRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.GeneroResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Genero;
import com.kenny.lopez.example.examenlopezlp2.mapper.GeneroMapper;
import com.kenny.lopez.example.examenlopezlp2.repository.GeneroRepository;
import com.kenny.lopez.example.examenlopezlp2.service.GeneroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;
    private final GeneroMapper generoMapper;

    @Override
    public List<GeneroResponseDTO> findAll() {
        return generoRepository.findAll()
                .stream()
                .map(generoMapper::toResponseDTO)
                .toList();
    }

    @Override
    public GeneroResponseDTO findById(UUID id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));
        return generoMapper.toResponseDTO(genero);
    }

    @Override
    public GeneroResponseDTO save(GeneroRequestDTO dto) {
        Genero genero = generoMapper.toEntity(dto);
        genero = generoRepository.save(genero);
        return generoMapper.toResponseDTO(genero);
    }

    @Override
    public GeneroResponseDTO update(UUID id, GeneroRequestDTO dto) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        genero.setNombre(dto.getNombre());
        genero.setDescripcion(dto.getDescripcion());

        genero = generoRepository.save(genero);
        return generoMapper.toResponseDTO(genero);
    }

    @Override
    public void delete(UUID id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));
        generoRepository.delete(genero);
    }
}
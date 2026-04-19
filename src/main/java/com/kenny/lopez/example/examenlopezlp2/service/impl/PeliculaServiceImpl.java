package com.kenny.lopez.example.examenlopezlp2.service.impl;

import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaConGenerosRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.PeliculaResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Director;
import com.kenny.lopez.example.examenlopezlp2.entity.Genero;
import com.kenny.lopez.example.examenlopezlp2.entity.Pelicula;
import com.kenny.lopez.example.examenlopezlp2.entity.PeliculaGenero;
import com.kenny.lopez.example.examenlopezlp2.mapper.PeliculaMapper;
import com.kenny.lopez.example.examenlopezlp2.repository.DirectorRepository;
import com.kenny.lopez.example.examenlopezlp2.repository.GeneroRepository;
import com.kenny.lopez.example.examenlopezlp2.repository.PeliculaGeneroRepository;
import com.kenny.lopez.example.examenlopezlp2.repository.PeliculaRepository;
import com.kenny.lopez.example.examenlopezlp2.service.PeliculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;
    private final PeliculaGeneroRepository peliculaGeneroRepository;
    private final PeliculaMapper peliculaMapper;

    @Override
    public List<PeliculaResponseDTO> findAll() {
        return peliculaRepository.findAll()
                .stream()
                .map(this::buildResponse)
                .toList();
    }

    @Override
    public PeliculaResponseDTO findById(UUID id) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));
        return buildResponse(pelicula);
    }

    @Override
    public PeliculaResponseDTO save(PeliculaRequestDTO dto) {
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        Pelicula pelicula = peliculaMapper.toEntity(dto);
        pelicula.setDirector(director);

        pelicula = peliculaRepository.save(pelicula);
        return buildResponse(pelicula);
    }

    @Override
    public PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));

        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        pelicula.setTitulo(dto.getTitulo());
        pelicula.setSinopsis(dto.getSinopsis());
        pelicula.setAnyoEstreno(dto.getAnyoEstreno());
        pelicula.setDuracionMinutos(dto.getDuracionMinutos());
        pelicula.setClasificacion(dto.getClasificacion());
        pelicula.setDirector(director);

        pelicula = peliculaRepository.save(pelicula);
        return buildResponse(pelicula);
    }

    @Override
    public void delete(UUID id) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));

        peliculaGeneroRepository.deleteByPelicula(pelicula);
        peliculaRepository.delete(pelicula);
    }

    @Override
    public PeliculaResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto) {
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        Pelicula pelicula = Pelicula.builder()
                .titulo(dto.getTitulo())
                .sinopsis(dto.getSinopsis())
                .anyoEstreno(dto.getAnyoEstreno())
                .duracionMinutos(dto.getDuracionMinutos())
                .clasificacion(dto.getClasificacion())
                .director(director)
                .build();

        pelicula = peliculaRepository.save(pelicula);

        for (UUID generoId : dto.getGeneroIds()) {
            Genero genero = generoRepository.findById(generoId)
                    .orElseThrow(() -> new RuntimeException("Género no encontrado"));

            PeliculaGenero peliculaGenero = PeliculaGenero.builder()
                    .pelicula(pelicula)
                    .genero(genero)
                    .build();

            peliculaGeneroRepository.save(peliculaGenero);
        }

        return buildResponse(pelicula);
    }

    private PeliculaResponseDTO buildResponse(Pelicula pelicula) {
        List<String> generos = peliculaGeneroRepository.findByPelicula(pelicula)
                .stream()
                .map(pg -> pg.getGenero().getNombre())
                .toList();

        return PeliculaResponseDTO.builder()
                .id(pelicula.getId())
                .titulo(pelicula.getTitulo())
                .sinopsis(pelicula.getSinopsis())
                .anyoEstreno(pelicula.getAnyoEstreno())
                .duracionMinutos(pelicula.getDuracionMinutos())
                .clasificacion(pelicula.getClasificacion())
                .nombreDirector(pelicula.getDirector().getNombre())
                .generos(generos)
                .build();
    }
}
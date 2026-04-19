package com.kenny.lopez.example.examenlopezlp2.controller;

import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaConGenerosRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.PeliculaResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.service.PeliculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculaService peliculaService;

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> findAll() {
        return ResponseEntity.ok(peliculaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(peliculaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> save(@Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> update(@PathVariable UUID id,
                                                      @Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.ok(peliculaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        peliculaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/con-generos")
    public ResponseEntity<PeliculaResponseDTO> saveConGeneros(
            @Valid @RequestBody PeliculaConGenerosRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaService.saveConGeneros(dto));
    }
}
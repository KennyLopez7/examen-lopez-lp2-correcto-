package com.kenny.lopez.example.examenlopezlp2.controller;

import com.kenny.lopez.example.examenlopezlp2.dto.request.GeneroRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.GeneroResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.service.GeneroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/generos")
@RequiredArgsConstructor
public class GeneroController {

    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<GeneroResponseDTO>> findAll() {
        return ResponseEntity.ok(generoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(generoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<GeneroResponseDTO> save(@Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(generoService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> update(@PathVariable UUID id,
                                                    @Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.ok(generoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        generoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
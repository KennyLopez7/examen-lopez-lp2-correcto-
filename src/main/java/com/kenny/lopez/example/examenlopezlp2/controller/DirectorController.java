package com.kenny.lopez.example.examenlopezlp2.controller;

import com.kenny.lopez.example.examenlopezlp2.dto.request.DirectorRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.DirectorResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.service.DirectorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {

    private final DirectorService directorService;

    @GetMapping
    public ResponseEntity<List<DirectorResponseDTO>> findAll() {
        return ResponseEntity.ok(directorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(directorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DirectorResponseDTO> save(@Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(directorService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> update(@PathVariable UUID id,
                                                      @Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.ok(directorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        directorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
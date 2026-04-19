package com.kenny.lopez.example.examenlopezlp2.dto.response;


import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PeliculaResponseDTO {

    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private String nombreDirector;
    private List<String> generos;
}
package com.kenny.lopez.example.examenlopezlp2.dto.response;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DirectorResponseDTO {

    private UUID id;
    private String nombre;
    private String nacionalidad;
    private Integer anyoNacimiento;
}
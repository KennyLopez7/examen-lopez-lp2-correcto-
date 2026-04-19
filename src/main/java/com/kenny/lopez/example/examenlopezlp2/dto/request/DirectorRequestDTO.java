package com.kenny.lopez.example.examenlopezlp2.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DirectorRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no debe superar los 100 caracteres")
    private String nombre;

    @Size(max = 100, message = "La nacionalidad no debe superar los 100 caracteres")
    private String nacionalidad;

    private Integer anyoNacimiento;
}
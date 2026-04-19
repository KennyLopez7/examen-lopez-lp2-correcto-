package com.kenny.lopez.example.examenlopezlp2.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PeliculaConGenerosRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no debe superar los 200 caracteres")
    private String titulo;

    @Size(max = 1000, message = "La sinopsis no debe superar los 1000 caracteres")
    private String sinopsis;

    @NotNull(message = "El año de estreno es obligatorio")
    private Integer anyoEstreno;

    @NotNull(message = "La duración es obligatoria")
    @Min(value = 1, message = "La duración mínima es 1")
    private Integer duracionMinutos;

    @Size(max = 10, message = "La clasificación no debe superar los 10 caracteres")
    private String clasificacion;

    @NotNull(message = "El directorId es obligatorio")
    private UUID directorId;

    @NotEmpty(message = "Debe enviar al menos un género")
    private List<UUID> generoIds;
}
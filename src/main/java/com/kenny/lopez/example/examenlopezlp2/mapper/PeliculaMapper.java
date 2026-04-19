package com.kenny.lopez.example.examenlopezlp2.mapper;

import com.kenny.lopez.example.examenlopezlp2.dto.request.PeliculaRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Pelicula;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PeliculaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);
}
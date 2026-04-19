package com.kenny.lopez.example.examenlopezlp2.mapper;

import com.kenny.lopez.example.examenlopezlp2.dto.request.GeneroRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.GeneroResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Genero;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GeneroMapper {

    @Mapping(target = "id", ignore = true)
    Genero toEntity(GeneroRequestDTO dto);

    GeneroResponseDTO toResponseDTO(Genero entity);
}
package com.kenny.lopez.example.examenlopezlp2.mapper;

import com.kenny.lopez.example.examenlopezlp2.dto.request.DirectorRequestDTO;
import com.kenny.lopez.example.examenlopezlp2.dto.response.DirectorResponseDTO;
import com.kenny.lopez.example.examenlopezlp2.entity.Director;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DirectorMapper {

    @Mapping(target = "id", ignore = true)
    Director toEntity(DirectorRequestDTO dto);

    DirectorResponseDTO toResponseDTO(Director entity);
}
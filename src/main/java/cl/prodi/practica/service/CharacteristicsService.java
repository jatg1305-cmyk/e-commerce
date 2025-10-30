package cl.prodi.practica.service;

import cl.prodi.practica.dto.CharacteristicsRequestDto;
import cl.prodi.practica.dto.CharacteristicsResponseDto;


import java.util.List;

public interface CharacteristicsService {

    CharacteristicsResponseDto create(CharacteristicsRequestDto characteristicsRequestDto);

    List<CharacteristicsResponseDto> fyndAll();

    CharacteristicsResponseDto getCharacteristicsById(Long id);

    CharacteristicsResponseDto update(Long id, CharacteristicsRequestDto characteristicsRequestDto);

    void delete(Long id);


}

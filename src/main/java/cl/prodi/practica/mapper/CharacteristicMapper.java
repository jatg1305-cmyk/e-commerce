package cl.prodi.practica.mapper;

import cl.prodi.practica.dto.CharacteristicsRequestDto;
import cl.prodi.practica.dto.CharacteristicsResponseDto;
import cl.prodi.practica.entity.CharacteristicsEntity;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface CharacteristicMapper {

    CharacteristicsEntity mapToEntity(CharacteristicsRequestDto characteristicsRequestDto);

    CharacteristicsResponseDto mapToResponseDto(CharacteristicsEntity characteristicsEntity);

    List<CharacteristicsResponseDto> mapToResponseDto(List<CharacteristicsEntity> characteristicsEntityList);

    List<CharacteristicsEntity> mapToEntity(List<CharacteristicsRequestDto> characteristicsRequestDtoList);

}

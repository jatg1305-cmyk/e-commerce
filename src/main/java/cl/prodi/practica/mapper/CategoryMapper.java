package cl.prodi.practica.mapper;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import cl.prodi.practica.dto.category.CategoryResponseDto;
import cl.prodi.practica.entity.CategoryEntity;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper (componentModel = "spring")
public interface CategoryMapper {

    CategoryEntity mapToEntity(CategoryRequestDto categoryRequestDto);

    CategoryResponseDto mapToResponseDto(CategoryEntity categoryEntity);

    CategoryRequestDto mapToDto(CategoryEntity categoryEntity);

    List<CategoryResponseDto> mapToDto(List<CategoryEntity> categoryEntities);

    List<CategoryEntity> mapToEntity(List<CategoryRequestDto> categoryRequestDtos);


}

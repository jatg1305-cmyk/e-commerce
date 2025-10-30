package cl.prodi.practica.service;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import cl.prodi.practica.dto.category.CategoryResponseDto;


import java.util.List;

public interface CategoryService {

    CategoryResponseDto create(CategoryRequestDto category);

    List<CategoryResponseDto> findAll();

    CategoryResponseDto findById(Long id);

    CategoryResponseDto update(Long id,CategoryRequestDto categoryRequestDto);

    void deleteCategory(Long id);

}

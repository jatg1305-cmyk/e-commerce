package cl.prodi.practica.service;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import cl.prodi.practica.dto.category.CategoryResponseDto;
import cl.prodi.practica.entity.CategoryEntity;
import cl.prodi.practica.mapper.CategoryMapper;
import cl.prodi.practica.repository.CatalogRepository;
import cl.prodi.practica.repository.CategoryEntityRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryEntityRepository categoryEntityRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponseDto create(CategoryRequestDto categoryRequestDto) {
        CategoryEntity categorymapped = categoryMapper.mapToEntity(categoryRequestDto);
        CategoryEntity categorysaved = categoryEntityRepository.save(categorymapped);
            return categoryMapper.mapToResponseDto(categorysaved);
    }

    @Override
    public List<CategoryResponseDto> findAll() {
        List<CategoryEntity> categoryEntityList = categoryEntityRepository.findAll();
        return categoryMapper.mapToDto(categoryEntityList);
    }

    @Override
    public CategoryResponseDto findById(Long id) {
        Optional<CategoryEntity> category = categoryEntityRepository.findById(id);
        return categoryMapper.mapToResponseDto(category.orElse(null));
    }

    @Override
    public CategoryResponseDto update(Long id, CategoryRequestDto categoryRequestDto) {
        CategoryEntity categoryfounded = categoryEntityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        categoryfounded.setName(categoryRequestDto.getName());
        CategoryEntity categorymapped = categoryEntityRepository.saveAndFlush(categoryfounded);
        return categoryMapper.mapToResponseDto(categorymapped);

    }

    @Override
    public void deleteCategory(Long id) {
        categoryEntityRepository.deleteById(id);
    }
}

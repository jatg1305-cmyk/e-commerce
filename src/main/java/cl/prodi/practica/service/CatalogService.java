package cl.prodi.practica.service;

import cl.prodi.practica.dto.ProductRequestDto;
import cl.prodi.practica.dto.ProductResponseDto;
import cl.prodi.practica.entity.ProductEntity;

import java.util.List;

public interface CatalogService {

    List<ProductResponseDto> findAll();

    ProductResponseDto findById(Long id);

    void deleteById(Long id);

    ProductResponseDto create(ProductRequestDto productRequestDto);

    ProductEntity update(Long id, ProductRequestDto productRequestDto);
}

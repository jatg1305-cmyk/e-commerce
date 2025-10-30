package cl.prodi.practica.service;

import cl.prodi.practica.dto.ProductRequestDto;
import cl.prodi.practica.dto.ProductResponseDto;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.mapper.CatalogMapper;
import cl.prodi.practica.repository.CatalogRepository;
import cl.prodi.practica.repository.CategoryEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CatalogServiceImpl implements CatalogService {

    private final CategoryEntityRepository categoryEntityRepository;
    private final CatalogRepository catalogRepository;
    private final CatalogMapper catalogMapper;


    @Override
    public ProductResponseDto create(ProductRequestDto productRequestDto) {
//        var category = categoryEntityRepository.findById(productRequestDto.getCategory())
//                .orElseThrow(() -> new RuntimeException("Category not exist"));
//
//        var productModel = catalogMapper.mapToEntity(productRequestDto, category);
//        var productCreated = catalogRepository.save(productModel);
//        List<ProductsCategoryEntity> productCategories = productCreated.getProductCategories();
//        productCategories.add(new ProductsCategoryEntity(productCreated, category));
//        var productCategoryLinked = catalogRepository.saveAndFlush(productModel);
//        return catalogMapper.mapToDto(productCategoryLinked);
        return null;
    }

    @Override
    public List<ProductResponseDto> findAll() {
        List<ProductEntity> allproducts = catalogRepository.findAll();
        return catalogMapper.mapListToDto(allproducts);
    }

    @Override
    public ProductResponseDto findById(Long id) {
        Optional<ProductEntity> productEntity = catalogRepository.findById(id);
        return catalogMapper.mapToDto(productEntity.orElse(null));
    }


    @Override
    public ProductEntity update(Long id, ProductRequestDto productRequestDto) {
        var productEntity = catalogRepository.findById(id).orElse(null);



        return catalogRepository.saveAndFlush(productEntity);
    }

    @Override
    public void deleteById(Long id) {
        catalogRepository.deleteById(id);
    }


}

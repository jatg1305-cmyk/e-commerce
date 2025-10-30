package cl.prodi.practica.mapper;

import cl.prodi.practica.dto.ProductRequestDto;
import cl.prodi.practica.dto.ProductResponseDto;
import cl.prodi.practica.entity.CategoryEntity;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.entity.pivotes.ProductsCategoryEntity;
import org.mapstruct.*;
import org.springframework.context.annotation.Import;

import java.util.List;


@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
@Import({
        CategoryMapper.class,
//        CharacteristicMapper.class,
        ProductCategoryMapper.class
})
public interface CatalogMapper {

//    @Mapping(ignore = true, target = "productCategories")
    ProductEntity mapToEntity(ProductRequestDto productRequestDto, @Context CategoryEntity categoryEntity);

    ProductResponseDto mapToDto(ProductEntity productEntity);

    List<ProductResponseDto> mapListToDto(List<ProductEntity> productEntityList);


//
//
//    @Mapping(source = "productRequestDto.name", target = "name")
//    @Mapping(source = "productRequestDto.description", target = "description")
//    @Mapping(source = "productRequestDto.price", target = "price")
//    @Mapping(source = ".", target = "productCategories", qualifiedByName = "mapCategories")
//     void partialUpdateEntity(ProductRequestDto productRequestDto,
//                                             CategoryEntity category,
//                                             @MappingTarget ProductEntity productEntity);

    @Named("mapCategories")
    default List<ProductsCategoryEntity> mapCategories(ProductRequestDto productRequestDto, ProductEntity productEntity) {
        List<ProductsCategoryEntity> productCategories = productEntity.getProductCategories();
        ProductsCategoryEntity productsCategoryEntity = new ProductsCategoryEntity();
        productsCategoryEntity.setProductCategoryId(productEntity);
//        productsCategoryEntity.setCategoryId(new CategoryEntity(productRequestDto.getCategory(), null, null));
        productCategories.add(productsCategoryEntity);
        return productCategories;
    }


}

package cl.prodi.practica.mapper;

import cl.prodi.practica.entity.CategoryEntity;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.entity.pivotes.ProductsCategoryEntity;
import cl.prodi.practica.entity.ids.ProductCategoryId;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductCategoryMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "product.id", target = "productCategoryId")
    @Mapping(source = "category.id", target = "categoryId")
    ProductCategoryId mapId(ProductEntity product, CategoryEntity category);

    @Mapping(target = "categoryId", source = "category")
    @Mapping(target = "productCategoryId", source = "product")
    ProductsCategoryEntity productCategoryToEntity(ProductEntity product, CategoryEntity category);

    @Mapping(source = "categoryId", target = "categoryId.id")
    @Mapping(source = "product.id", target = "productCategoryId.id")
    ProductsCategoryEntity map(Long categoryId, ProductEntity product);
}

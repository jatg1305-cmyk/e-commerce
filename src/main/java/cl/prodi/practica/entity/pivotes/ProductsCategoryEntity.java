package cl.prodi.practica.entity.pivotes;

import cl.prodi.practica.entity.CategoryEntity;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.entity.ids.ProductCategoryId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@IdClass(ProductCategoryId.class)
public class ProductsCategoryEntity {

    @Id
    @JoinColumn(name = "product_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductEntity productCategoryId;

    @Id
    @JoinColumn(name = "category_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CategoryEntity categoryId;
}

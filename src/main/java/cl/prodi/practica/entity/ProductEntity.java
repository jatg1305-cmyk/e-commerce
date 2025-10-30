package cl.prodi.practica.entity;

import cl.prodi.practica.entity.pivotes.ProductsCategoryEntity;
import cl.prodi.practica.entity.pivotes.ProductsCharacteristicsEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name ="products")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String name;
    private String description;
    private String price;

    @OneToMany(targetEntity = ProductsCategoryEntity.class,
            mappedBy = "productCategoryId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductsCategoryEntity> productCategories = new ArrayList<>();

    @OneToMany(targetEntity = ProductsCharacteristicsEntity.class,
            mappedBy = "characteristicsProductId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductsCharacteristicsEntity> productCharacteristics = new ArrayList<>();

}

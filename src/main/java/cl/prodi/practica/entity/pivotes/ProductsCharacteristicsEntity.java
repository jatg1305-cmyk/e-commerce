package cl.prodi.practica.entity.pivotes;

import cl.prodi.practica.entity.CharacteristicsEntity;
import cl.prodi.practica.entity.ProductEntity;
import cl.prodi.practica.entity.ids.ProductCharacteristicsId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@IdClass(ProductCharacteristicsId.class)
public class ProductsCharacteristicsEntity {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private ProductEntity characteristicsProductId;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "characteristics_id")
    private CharacteristicsEntity characteristicsId;
}

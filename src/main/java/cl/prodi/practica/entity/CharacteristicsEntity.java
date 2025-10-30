package cl.prodi.practica.entity;

import cl.prodi.practica.entity.pivotes.ProductsCharacteristicsEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "characteristics")
public class CharacteristicsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @OneToMany(mappedBy = "characteristicsId", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ProductsCharacteristicsEntity> productsCharacteristics = new ArrayList<>();
}

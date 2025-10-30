package cl.prodi.practica.dto;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private CategoryRequestDto category;
    private CharacteristicsResponseDto characteristics;
    private String price;
}

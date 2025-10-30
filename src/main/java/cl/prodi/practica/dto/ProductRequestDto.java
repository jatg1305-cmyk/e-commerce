package cl.prodi.practica.dto;

import cl.prodi.practica.dto.category.CategoryRequestDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductRequestDto {
    private String name;
    private String description;
    private CategoryRequestDto category;
    private CharacteristicsResponseDto characteristics;
    private Double price;
}

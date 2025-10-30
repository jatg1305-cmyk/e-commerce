package cl.prodi.practica.entity.ids;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductCharacteristicsId implements Serializable {

    private Long characteristicsProductId;
    private Long characteristicsId;
}

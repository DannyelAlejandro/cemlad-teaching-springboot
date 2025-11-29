package ec.edu.cemlad.learning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreateUpdateDto {
    private String name;
    private String code;
    private BigDecimal price;
}

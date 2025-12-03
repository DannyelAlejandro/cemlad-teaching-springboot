package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "EditProduct", description = "DTO for editing product discount")
public class EditProductDto {
    @Schema(description = "Discount percentage to apply", example = "10.00")
    private BigDecimal discount;
}

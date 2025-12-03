package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Product", description = "Represents a product in the system")
public class ProductDto {
    @Schema(description = "Unique identifier of the product", example = "1")
    Integer id;
    
    @Schema(description = "Name of the product", example = "Laptop", minLength = 1, maxLength = 50)
    private String name;
    
    @Schema(description = "Product code", example = "PROD001", minLength = 1, maxLength = 10)
    private String code;
    
    @Schema(description = "Price of the product", example = "999.99")
    private BigDecimal price;
}

package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "AddProduct", description = "DTO for adding a product to a cart")
public class AddProductDto {
    @Schema(description = "Product ID to add to the cart", example = "1")
    private Integer productId;
}

package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "CartCreate", description = "DTO for creating a new cart")
public class CartCreateDto {
    @Schema(description = "Customer ID for the new cart", example = "3")
    Integer customerId;
}

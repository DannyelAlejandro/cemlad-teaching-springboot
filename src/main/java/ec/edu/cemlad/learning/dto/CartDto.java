package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Cart", description = "Represents a shopping cart")
public class CartDto {
    @Schema(description = "Unique identifier of the cart", example = "1")
    private Integer id;
    
    @Schema(description = "Customer ID associated with this cart", example = "3")
    private Integer customerId;
    
    @Schema(description = "Status of the cart (ACT=Active, INA=Inactive, END=Finished, CAN=Cancelled)", example = "ACT", maxLength = 3)
    private String status;
    
    @Schema(description = "Total amount in the cart", example = "1999.98")
    private Double total;
    
    @Schema(description = "List of products in the cart")
    private List<ProductDto> products;
}

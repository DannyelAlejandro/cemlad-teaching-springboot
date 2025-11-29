package ec.edu.cemlad.learning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartDto {
    private Integer id;
    private Integer customerId;
    private String status;
    private Double total;
    private List<ProductDto> products;
}

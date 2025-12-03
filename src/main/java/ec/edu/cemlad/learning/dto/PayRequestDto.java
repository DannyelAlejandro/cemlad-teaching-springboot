package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "PayRequest", description = "DTO for payment request")
public class PayRequestDto {
    @Schema(description = "Payment method (CARD or CASH)", example = "CARD")
    String method;
    
    @Schema(description = "Payment amount", example = "1999.98")
    BigDecimal amount;
}

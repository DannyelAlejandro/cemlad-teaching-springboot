package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "PayResponse", description = "DTO for payment response")
public class PayResponseDto {
    @Schema(description = "Payment response message", example = "Payment processed successfully")
    String message;
}

package ec.edu.cemlad.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Home", description = "DTO for home endpoint response")
public class HomeDto {
    @Schema(description = "Welcome message", example = "Welcome to Learning Spring Boot API")
    private String message;
}

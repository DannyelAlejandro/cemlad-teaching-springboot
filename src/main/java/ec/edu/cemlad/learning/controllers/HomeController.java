package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.HomeDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@Tag(name = "Home", description = "Home endpoint")
public class HomeController {
    @GetMapping
    @Operation(summary = "Welcome message", description = "Get welcome message from the API")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Welcome message retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = HomeDto.class)))
    })
    public ResponseEntity<HomeDto> index() {
        HomeDto homeDto = new HomeDto("Spring Boot API - CEMLAD: Desarrollo de Software Empresarial");
        return ResponseEntity.ok(homeDto);
    }
}

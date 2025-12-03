package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.ProductCreateUpdateDto;
import ec.edu.cemlad.learning.dto.ProductDto;
import ec.edu.cemlad.learning.services.IProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/v1/products")
@Tag(name = "Product Management", description = "APIs for managing products")
public class ProductController {
    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @Operation(summary = "List all products", description = "Retrieve a list of all available products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class)))
    })
    public ResponseEntity<List<ProductDto>> index() {
        return ResponseEntity.ok(this.productService.findAllProducts());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Retrieve a specific product by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product found successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    public ResponseEntity<ProductDto> show(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Integer id) {
        return ResponseEntity.ok(this.productService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new product", description = "Create a new product in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class)))
    })
    public ResponseEntity<ProductDto> store(
            @Parameter(description = "Product creation data")
            @RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.create(productCreateUpdateDto));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update product", description = "Update an existing product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    public ResponseEntity<ProductDto> update(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "Product update data")
            @RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.update(id, productCreateUpdateDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product", description = "Delete a product from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    public ResponseEntity<?> delete(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Integer id) {
        this.productService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}

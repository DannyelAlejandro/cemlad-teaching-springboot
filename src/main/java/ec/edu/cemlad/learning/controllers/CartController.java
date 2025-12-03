package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.*;
import ec.edu.cemlad.learning.services.ICartService;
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

@RestController
@CrossOrigin("*")
@RequestMapping("/v1/carts")
@Tag(name = "Cart Management", description = "APIs for managing shopping carts")
public class CartController {
    private final ICartService cartService;

    public CartController(ICartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get cart by ID", description = "Retrieve a specific cart by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cart found successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CartDto.class))),
            @ApiResponse(responseCode = "404", description = "Cart not found")
    })
    public ResponseEntity<CartDto> show(
            @Parameter(description = "Cart ID", example = "1")
            @PathVariable Integer id) {
        return ResponseEntity.ok(this.cartService.findCartById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new cart", description = "Create a new shopping cart for a customer")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cart created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CartDto.class)))
    })
    public ResponseEntity<CartDto> store(
            @Parameter(description = "Cart creation data")
            @RequestBody CartCreateDto cartCreateDto) {
        CartDto cartDto = this.cartService.createCart(cartCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(cartDto);
    }

    @PostMapping("/{id}")
    @Operation(summary = "Add product to cart", description = "Add a product to an existing cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product added to cart successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CartDto.class))),
            @ApiResponse(responseCode = "404", description = "Cart or product not found")
    })
    public ResponseEntity<CartDto> addProduct(
            @Parameter(description = "Cart ID", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "Product to add")
            @RequestBody AddProductDto addProductDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.cartService.addProductToCart(id, addProductDto));
    }

    @DeleteMapping("/{id}/products/{productId}")
    @Operation(summary = "Remove product from cart", description = "Remove a specific product from a cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product removed from cart successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CartDto.class))),
            @ApiResponse(responseCode = "404", description = "Cart or product not found")
    })
    public ResponseEntity<CartDto> removeProduct(
            @Parameter(description = "Cart ID", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "Product ID to remove", example = "1")
            @PathVariable Integer productId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.cartService.removeProductFromCart(id, productId));
    }

    @PostMapping("/{id}/pay")
    @Operation(summary = "Process payment", description = "Process payment for a cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Payment processed successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PayResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Cart not found")
    })
    public ResponseEntity<PayResponseDto> pay(
            @Parameter(description = "Cart ID", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "Payment details")
            @RequestBody PayRequestDto payRequestDto) {
        return ResponseEntity.status(HttpStatus.OK).body(this.cartService.payCart(id, payRequestDto));
    }
}

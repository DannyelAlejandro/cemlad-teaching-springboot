package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.*;
import ec.edu.cemlad.learning.services.ICartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carts")
public class CartController {
    private final ICartService cartService;

    public CartController(ICartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartDto> show(@PathVariable Integer id) {
        return ResponseEntity.ok(this.cartService.findCartById(id));
    }

    @PostMapping
    public ResponseEntity<CartDto> store(@RequestBody CartCreateDto cartCreateDto) {
        CartDto cartDto = this.cartService.createCart(cartCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(cartDto);
    }

    @PostMapping("/{id}")
    public ResponseEntity<CartDto> addProduct(@PathVariable Integer id, @RequestBody AddProductDto addProductDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.cartService.addProductToCart(id, addProductDto));
    }

    @DeleteMapping("/{id}/products/{productId}")
    public ResponseEntity<CartDto> removeProduct(@PathVariable Integer id, @PathVariable Integer productId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.cartService.removeProductFromCart(id, productId));
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<PayResponseDto> pay(@PathVariable Integer id, @RequestBody PayRequestDto payRequestDto) {
        return ResponseEntity.status(HttpStatus.OK).body(this.cartService.payCart(id, payRequestDto));
    }
}

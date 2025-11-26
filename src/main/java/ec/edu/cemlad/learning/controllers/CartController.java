package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.CartCreateUpdateDto;
import ec.edu.cemlad.learning.dto.CartResponseDto;
import ec.edu.cemlad.learning.dto.ProductResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {
    @GetMapping("/{id}")
    public ResponseEntity<CartResponseDto> show(@PathVariable Long id) {
        CartResponseDto cartResponseDto = new CartResponseDto();
        cartResponseDto.setId(id);
        cartResponseDto.setCustomerId(Long.valueOf("1"));
        cartResponseDto.setTotal(Double.valueOf("9.98"));
        cartResponseDto.setStatus("ACTIVE");

        List<ProductResponseDto> products = new ArrayList<>();
        products.add(new ProductResponseDto(Long.valueOf("1"), "Product 1", "PROD1", 9.99));
        products.add(new ProductResponseDto(Long.valueOf("2"), "Product 2", "PROD2", 8.99));
        products.add(new ProductResponseDto(Long.valueOf("3"), "Product 3", "PROD3", 7.99));
        products.add(new ProductResponseDto(Long.valueOf("4"), "Product 4", "PROD4", 6.99));
        products.add(new ProductResponseDto(Long.valueOf("5"), "Product 5", "PROD5", 5.99));
        cartResponseDto.setProducts(products);

        return ResponseEntity.ok(cartResponseDto);
    }

    @PostMapping
    public ResponseEntity<CartResponseDto> store(@RequestBody CartCreateUpdateDto cartCreateUpdateDto) {
        CartResponseDto cartResponseDto = new CartResponseDto();
        cartResponseDto.setId(Long.valueOf("2"));
        cartResponseDto.setCustomerId(cartCreateUpdateDto.getCustomerId());
        cartResponseDto.setTotal(Double.valueOf("9.98"));
        cartResponseDto.setStatus("ACTIVE");

        List<ProductResponseDto> products = new ArrayList<>();
        cartResponseDto.setProducts(products);

        return ResponseEntity.status(HttpStatus.CREATED).body(cartResponseDto);
    }
}

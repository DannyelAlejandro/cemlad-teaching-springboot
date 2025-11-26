package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.ProductCreateUpdateDto;
import ec.edu.cemlad.learning.dto.ProductResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> index() {
        List<ProductResponseDto> list = new ArrayList<>();
        list.add(new ProductResponseDto(Long.getLong("1"), "Product 1", "PROD1", 9.99));
        list.add(new ProductResponseDto(Long.getLong("2"), "Product 2", "PROD2", 8.99));
        list.add(new ProductResponseDto(Long.getLong("3"), "Product 3", "PROD3", 7.99));
        list.add(new ProductResponseDto(Long.getLong("4"), "Product 4", "PROD4", 6.99));

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> show(@PathVariable Long id) {
        return ResponseEntity.ok(new ProductResponseDto(id, "Product 3", "PROD3", 7.99));
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> store(@RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(Long.getLong("5"));
        productResponseDto.setName(productCreateUpdateDto.getName());
        productResponseDto.setCode(productCreateUpdateDto.getCode());
        productResponseDto.setPrice(productCreateUpdateDto.getPrice());

        return ResponseEntity.status(HttpStatus.CREATED).body(productResponseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Long id, @RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(id);
        productResponseDto.setName(productCreateUpdateDto.getName());
        productResponseDto.setCode(productCreateUpdateDto.getCode());
        productResponseDto.setPrice(productCreateUpdateDto.getPrice());

        return ResponseEntity.status(HttpStatus.OK).body(productResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}

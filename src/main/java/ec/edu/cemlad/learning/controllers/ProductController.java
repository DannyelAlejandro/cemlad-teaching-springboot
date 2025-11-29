package ec.edu.cemlad.learning.controllers;

import ec.edu.cemlad.learning.dto.ProductCreateUpdateDto;
import ec.edu.cemlad.learning.dto.ProductDto;
import ec.edu.cemlad.learning.services.IProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> index() {
        return ResponseEntity.ok(this.productService.findAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> show(@PathVariable Integer id) {
        return ResponseEntity.ok(this.productService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ProductDto> store(@RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.create(productCreateUpdateDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductDto> update(@PathVariable Integer id, @RequestBody ProductCreateUpdateDto productCreateUpdateDto) {
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.update(id, productCreateUpdateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        this.productService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}

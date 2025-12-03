package ec.edu.cemlad.learning.services;

import ec.edu.cemlad.learning.dto.ProductCreateUpdateDto;
import ec.edu.cemlad.learning.dto.ProductDto;
import ec.edu.cemlad.learning.entities.Product;
import ec.edu.cemlad.learning.exceptions.ResourceNotFoundException;
import ec.edu.cemlad.learning.repositories.IProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService implements IProductService {
    private final IProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
        this.modelMapper = new ModelMapper();
    }

    @Override
    public List<ProductDto> findAllProducts() {
        return this.productRepository.findAll()
            .stream()
            .map(product -> modelMapper.map(product, ProductDto.class))
            .collect(Collectors.toList());
    }

    @Override
    public ProductDto findById(Integer id) {
        Product product = this.productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return this.modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto create(ProductCreateUpdateDto productCreateUpdateDto) {
        Product product = this.modelMapper.map(productCreateUpdateDto, Product.class);
        product.setId(null);
        product = this.productRepository.save(product);

        return this.modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto update(Integer id, ProductCreateUpdateDto productCreateUpdateDto) {
        Product product = this.productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(productCreateUpdateDto.getName());
        product.setCode(productCreateUpdateDto.getCode());
        product.setPrice(productCreateUpdateDto.getPrice());
        product = this.productRepository.save(product);

        return this.modelMapper.map(product, ProductDto.class);
    }

    @Override
    public void delete(Integer id) {
        Product product = this.productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        this.productRepository.delete(product);
    }
}

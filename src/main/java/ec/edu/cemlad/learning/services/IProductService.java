package ec.edu.cemlad.learning.services;

import ec.edu.cemlad.learning.dto.ProductCreateUpdateDto;
import ec.edu.cemlad.learning.dto.ProductDto;

import java.util.List;

public interface IProductService {
    public List<ProductDto> findAllProducts();
    public ProductDto findById(Integer id);
    public ProductDto create(ProductCreateUpdateDto productCreateUpdateDto);
    public ProductDto update(Integer id, ProductCreateUpdateDto productCreateUpdateDto);
    public void delete(Integer id);
}

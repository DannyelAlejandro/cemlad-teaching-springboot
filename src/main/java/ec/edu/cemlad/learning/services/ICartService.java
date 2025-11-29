package ec.edu.cemlad.learning.services;

import ec.edu.cemlad.learning.dto.AddProductDto;
import ec.edu.cemlad.learning.dto.CartCreateDto;
import ec.edu.cemlad.learning.dto.CartDto;
//import ec.edu.cemlad.learning.dto.EditProductDto;

public interface ICartService {
    public CartDto findCartById(Integer id);
    public CartDto createCart(CartCreateDto cartCreateDto);
    public CartDto addProductToCart(Integer id, AddProductDto addProductDto);
    //public CartDto editCartProduct(Integer id, EditProductDto editProductDto);
    public CartDto removeProductFromCart(Integer id, Integer productId);
}

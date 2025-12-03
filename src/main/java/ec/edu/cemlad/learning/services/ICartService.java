package ec.edu.cemlad.learning.services;

import ec.edu.cemlad.learning.dto.*;
//import ec.edu.cemlad.learning.dto.EditProductDto;

public interface ICartService {
    public CartDto findCartById(Integer id);
    public CartDto createCart(CartCreateDto cartCreateDto);
    public CartDto addProductToCart(Integer id, AddProductDto addProductDto);
    //public CartDto editCartProduct(Integer id, EditProductDto editProductDto);
    public CartDto removeProductFromCart(Integer id, Integer productId);
    public PayResponseDto payCart(Integer id, PayRequestDto payRequestDto);
}

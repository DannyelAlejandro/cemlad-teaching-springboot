package ec.edu.cemlad.learning.services;

import ec.edu.cemlad.learning.dto.*;
import ec.edu.cemlad.learning.entities.Cart;
import ec.edu.cemlad.learning.entities.Product;
import ec.edu.cemlad.learning.exceptions.ProductNotRemoveException;
import ec.edu.cemlad.learning.exceptions.ResourceNotFoundException;
import ec.edu.cemlad.learning.factories.IPaymentFactory;
import ec.edu.cemlad.learning.repositories.ICartRepository;
import ec.edu.cemlad.learning.repositories.IProductRepository;
import ec.edu.cemlad.learning.strategies.IPaymentStrategy;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class CartService implements ICartService {
    private final ICartRepository cartRepository;
    private final IProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final IPaymentFactory paymentFactory;

    public static final String STATUS_ACTIVE = "ACT";
    public static final String STATUS_INACTIVE = "INA";
    public static final String STATUS_FINISH = "END";
    public static final String STATUS_CANCELED = "CAN";

    public static final String CASH_METHOD = "CASH";
    public static final String CARD_METHOD = "CARD";

    public CartService(ICartRepository cartRepository,  IProductRepository productRepository,  IPaymentFactory paymentFactory) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.modelMapper = new ModelMapper();
        this.paymentFactory = paymentFactory;
    }

    @Override
    public CartDto findCartById(Integer id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        return this.modelMapper.map(cart, CartDto.class);
    }

    @Override
    public CartDto createCart(CartCreateDto cartCreateDto) {
        Cart cart = this.modelMapper.map(cartCreateDto, Cart.class);
        cart.setId(null);
        cart.setStatus(CartService.STATUS_ACTIVE);
        cart.setTotal(BigDecimal.valueOf(0));

        cart = this.cartRepository.save(cart);
        return this.modelMapper.map(cart, CartDto.class);
    }

    @Override
    public CartDto addProductToCart(Integer id, AddProductDto addProductDto) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        log.info("Adding product to cart " + cart);
        Product product = this.productRepository.findById(addProductDto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        log.info("Adding product to cart " + product);
        cart.getProducts().add(product);
        this.recalculateTotal(cart);
        cart = this.cartRepository.save(cart);

        return this.modelMapper.map(cart, CartDto.class);
    }

    /*@Override
    public CartDto editCartProduct(Integer id, EditProductDto editProductDto) {
        return null;
    }*/

    @Override
    public CartDto removeProductFromCart(Integer id, Integer productId) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        Product product = this.productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (!cart.getProducts().remove(product))
            throw new ProductNotRemoveException("Product not removed");

        this.recalculateTotal(cart);
        cart = this.cartRepository.save(cart);

        return this.modelMapper.map(cart, CartDto.class);
    }

    public PayResponseDto payCart(Integer id, PayRequestDto payRequestDto) {
        cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        IPaymentStrategy paymentStrategy = this.paymentFactory.getPaymentMethod(payRequestDto.getMethod());
        String message = paymentStrategy.pay();

        PayResponseDto payResponseDto = new PayResponseDto();
        payResponseDto.setMessage(message);

        return payResponseDto;
    }

    private void recalculateTotal(Cart cart) {
        BigDecimal total = cart.getProducts().stream()
                .map(p -> p.getPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotal(total);
    }
}

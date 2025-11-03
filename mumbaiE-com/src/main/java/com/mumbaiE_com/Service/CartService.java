package com.mumbaiE_com.Service;

import com.mumbaiE_com.DTO.CartDto.CartDtoResponse;
import com.mumbaiE_com.Entity.*;
import com.mumbaiE_com.Mapper.CartMapper;
import com.mumbaiE_com.Repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private VariantRepository variantRepository;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private BannerRepository bannerRepository;
    public CartDtoResponse addToCart(Long variantId, int quantity, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUser(user);
            return cartRepository.save(newCart);
        });

        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new EntityNotFoundException("Variant not found"));

        Product product = variant.getProduct();

        // validate stock
        if (quantity > variant.getQty()) {
            throw new IllegalArgumentException("Requested quantity exceeds available stock.");
        }

        // find existing cart item for this variant
        CartItem cartItem = (CartItem) cartItemRepository.findByCartAndVariant(cart, variant).orElse(null);
        if (cartItem == null) {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setVariant(variant);
            cartItem.setProduct(product);
            cartItem.setQuantity(0);
        }

        int totalQuantity = cartItem.getQuantity() + quantity;
        if (totalQuantity > variant.getQty()) {
            throw new IllegalArgumentException("Total quantity in cart exceeds available stock.");
        }

        // apply discount from banner (if any for product category)
        Optional<Banner> bannerOpt = bannerRepository.findByCategoryIgnoreCase(product.getCategory());
        double discount = bannerOpt.map(Banner::getDiscount).orElse(0.0);

        double discountedUnitPrice = calculateDiscountedPrice(variant.getPrice(), discount);

        cartItem.setQuantity(totalQuantity);
        cartItem.setDiscount(discount);
        cartItem.setDiscountedPrice(discountedUnitPrice * totalQuantity);

        cart.addCartItem(cartItem);
        cartItemRepository.save(cartItem);

        return cartMapper.toDtoResponse(cart);
    }

    private double calculateDiscountedPrice(double price, double discount) {
        return price - (price * discount / 100.0);
    }

    public CartDtoResponse removeFromCart(Long variantId, int quantity, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new EntityNotFoundException("Variant not found"));

        CartItem cartItem = (CartItem) cartItemRepository.findByCartAndVariant(cart, variant)
                .orElseThrow(() -> new EntityNotFoundException("Item not found in cart"));

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        int remainingQty = cartItem.getQuantity() - quantity;

        if (remainingQty > 0) {
            // Recalculate discount & total
            Optional<Banner> bannerOpt = bannerRepository.findByCategoryIgnoreCase(variant.getProduct().getCategory());
            double discount = bannerOpt.map(Banner::getDiscount).orElse(0.0);
            double discountedUnitPrice = calculateDiscountedPrice(variant.getPrice(), discount);

            cartItem.setQuantity(remainingQty);
            cartItem.setDiscount(discount);
            cartItem.setDiscountedPrice(discountedUnitPrice * remainingQty);

            cartItemRepository.save(cartItem);
        } else {
            // Remove item completely
            cart.getCartItems().remove(cartItem);
            cartItemRepository.delete(cartItem);
        }

        return cartMapper.toDtoResponse(cart);
    }

    public CartDtoResponse viewCart(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Cart is empty"));

        return cartMapper.toDtoResponse(cart);
    }

    public CartDtoResponse updateCartQuantity(Long variantId, int quantity, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUser(user);
            return cartRepository.save(newCart);
        });

        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new EntityNotFoundException("Variant not found"));

        CartItem cartItem = (CartItem) cartItemRepository.findByCartAndVariant(cart, variant).orElse(null);

        int updatedQuantity = (cartItem == null ? 0 : cartItem.getQuantity()) + quantity;

        if (updatedQuantity > variant.getQty()) {
            throw new IllegalArgumentException("Total quantity in cart exceeds available stock.");
        }

        if (updatedQuantity <= 0) {
            if (cartItem != null) {
                cart.getCartItems().remove(cartItem);
                cartItemRepository.delete(cartItem);
            }
        } else {
            if (cartItem == null) {
                cartItem = new CartItem();
                cartItem.setCart(cart);
                cartItem.setVariant(variant);
                cartItem.setProduct(variant.getProduct());
            }

            Optional<Banner> bannerOpt = bannerRepository.findByCategoryIgnoreCase(variant.getProduct().getCategory());
            double discount = bannerOpt.map(Banner::getDiscount).orElse(0.0);
            double discountedPrice = calculateDiscountedPrice(variant.getPrice(), discount);

            cartItem.setQuantity(updatedQuantity);
            cartItem.setDiscount(discount);
            cartItem.setDiscountedPrice(discountedPrice * updatedQuantity);

            cart.addCartItem(cartItem);
            cartItemRepository.save(cartItem);
        }

        return cartMapper.toDtoResponse(cart); // ✅ using MapStruct here
    }

    public int getCartItemCount(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Cart is empty"));

        return cart.getCartItems().size(); // Assuming cart has a List<CartItem> items
    }

}

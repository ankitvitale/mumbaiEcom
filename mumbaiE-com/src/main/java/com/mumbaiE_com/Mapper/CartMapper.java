package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.CartDto.CartDtoResponse;
import com.mumbaiE_com.DTO.CartDto.CartItemDto;
import com.mumbaiE_com.DTO.CartDto.CartItemResponse;
import com.mumbaiE_com.Entity.Cart;
import com.mumbaiE_com.Entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ShippingAddressMapper.class})
public interface CartMapper {


    @Mapping(target = "cartId", source = "id")
    @Mapping(target = "userEmail", source = "user.email")
    @Mapping(target = "cartItems", source = "cartItems")
    @Mapping(
            target = "totalPrice",
            expression = "java(cart.getCartItems().stream().mapToDouble(CartItem::getDiscountedPrice).sum())"
    )
    CartDtoResponse toDtoResponse(Cart cart);

    @Mapping(target = "variantId", source = "variant.id")
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "color", source = "variant.color")
    @Mapping(target = "size", source = "variant.size")
    @Mapping(target = "price", source = "variant.price")
    @Mapping(target = "discount", source = "discount") // from CartItem
    @Mapping(target = "discountedPrice", source = "discountedPrice") // from CartItem
    @Mapping(target = "imageUrls", source = "variant.imageUrls")
    CartItemResponse toItemResponse(CartItem item);





    @Mapping(source = "variant.id", target = "variantId")
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    CartItemDto toDto(CartItem cartItem);

}

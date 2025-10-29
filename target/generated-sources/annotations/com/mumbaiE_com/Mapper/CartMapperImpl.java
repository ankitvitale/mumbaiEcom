package com.mumbaiE_com.Mapper;

import com.mumbaiE_com.DTO.CartDto.CartDtoResponse;
import com.mumbaiE_com.DTO.CartDto.CartItemDto;
import com.mumbaiE_com.DTO.CartDto.CartItemResponse;
import com.mumbaiE_com.Entity.Cart;
import com.mumbaiE_com.Entity.CartItem;
import com.mumbaiE_com.Entity.Product;
import com.mumbaiE_com.Entity.User;
import com.mumbaiE_com.Entity.Variant;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-16T17:25:35+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class CartMapperImpl implements CartMapper {

    @Override
    public CartDtoResponse toDtoResponse(Cart cart) {
        if ( cart == null ) {
            return null;
        }

        CartDtoResponse cartDtoResponse = new CartDtoResponse();

        cartDtoResponse.setCartId( cart.getId() );
        cartDtoResponse.setUserEmail( cartUserEmail( cart ) );
        cartDtoResponse.setCartItems( cartItemListToCartItemResponseList( cart.getCartItems() ) );

        cartDtoResponse.setTotalPrice( cart.getCartItems().stream().mapToDouble(CartItem::getDiscountedPrice).sum() );

        return cartDtoResponse;
    }

    @Override
    public CartItemResponse toItemResponse(CartItem item) {
        if ( item == null ) {
            return null;
        }

        CartItemResponse cartItemResponse = new CartItemResponse();

        cartItemResponse.setVariantId( itemVariantId( item ) );
        cartItemResponse.setProductId( itemProductId( item ) );
        cartItemResponse.setProductName( itemProductName( item ) );
        cartItemResponse.setColor( itemVariantColor( item ) );
        cartItemResponse.setSize( itemVariantSize( item ) );
        cartItemResponse.setPrice( itemVariantPrice( item ) );
        cartItemResponse.setDiscount( item.getDiscount() );
        cartItemResponse.setDiscountedPrice( item.getDiscountedPrice() );
        List<String> imageUrls = itemVariantImageUrls( item );
        List<String> list = imageUrls;
        if ( list != null ) {
            cartItemResponse.setImageUrls( new ArrayList<String>( list ) );
        }
        cartItemResponse.setQuantity( item.getQuantity() );

        return cartItemResponse;
    }

    @Override
    public CartItemDto toDto(CartItem cartItem) {
        if ( cartItem == null ) {
            return null;
        }

        CartItemDto cartItemDto = new CartItemDto();

        cartItemDto.setVariantId( itemVariantId( cartItem ) );
        cartItemDto.setProductId( itemProductId( cartItem ) );
        cartItemDto.setProductName( itemProductName( cartItem ) );
        cartItemDto.setQuantity( cartItem.getQuantity() );
        cartItemDto.setDiscount( cartItem.getDiscount() );
        cartItemDto.setDiscountedPrice( cartItem.getDiscountedPrice() );

        return cartItemDto;
    }

    private String cartUserEmail(Cart cart) {
        User user = cart.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getEmail();
    }

    protected List<CartItemResponse> cartItemListToCartItemResponseList(List<CartItem> list) {
        if ( list == null ) {
            return null;
        }

        List<CartItemResponse> list1 = new ArrayList<CartItemResponse>( list.size() );
        for ( CartItem cartItem : list ) {
            list1.add( toItemResponse( cartItem ) );
        }

        return list1;
    }

    private Long itemVariantId(CartItem cartItem) {
        Variant variant = cartItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        return variant.getId();
    }

    private Long itemProductId(CartItem cartItem) {
        Product product = cartItem.getProduct();
        if ( product == null ) {
            return null;
        }
        return product.getId();
    }

    private String itemProductName(CartItem cartItem) {
        Product product = cartItem.getProduct();
        if ( product == null ) {
            return null;
        }
        return product.getName();
    }

    private String itemVariantColor(CartItem cartItem) {
        Variant variant = cartItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        return variant.getColor();
    }

    private String itemVariantSize(CartItem cartItem) {
        Variant variant = cartItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        return variant.getSize();
    }

    private double itemVariantPrice(CartItem cartItem) {
        Variant variant = cartItem.getVariant();
        if ( variant == null ) {
            return 0.0d;
        }
        return variant.getPrice();
    }

    private List<String> itemVariantImageUrls(CartItem cartItem) {
        Variant variant = cartItem.getVariant();
        if ( variant == null ) {
            return null;
        }
        return variant.getImageUrls();
    }
}

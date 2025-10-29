package com.mumbaiE_com.Service;

import com.mumbaiE_com.DTO.AddressDto.ShippingAddressDto;
import com.mumbaiE_com.DTO.CartDto.CartDtoResponse;
import com.mumbaiE_com.Entity.Cart;
import com.mumbaiE_com.Entity.ShippingAddress;
import com.mumbaiE_com.Entity.User;
import com.mumbaiE_com.Mapper.CartMapper;
import com.mumbaiE_com.Mapper.ShippingAddressMapper;
import com.mumbaiE_com.Repository.CartRepository;
import com.mumbaiE_com.Repository.ShippingAddressRepository;
import com.mumbaiE_com.Repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShippingAddressService {
    @Autowired
    private ShippingAddressRepository shippingAddressRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ShippingAddressMapper shippingAddressMapper;
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartMapper cartMapper;

    public CartDtoResponse addShippingAddress(ShippingAddressDto addressDto, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        ShippingAddress address = shippingAddressMapper.toEntity(addressDto);
        address.setUser(user);

        shippingAddressRepository.save(address);

        cart.setShippingAddress(address);
        cartRepository.save(cart);

        return cartMapper.toDtoResponse(cart);
    }

    public CartDtoResponse updateShippingAddress(Long addressId, ShippingAddressDto addressDto, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        ShippingAddress address = shippingAddressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found"));

        if (!address.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Address does not belong to this user");
        }

        // mapstruct update
        shippingAddressMapper.updateEntityFromDto(addressDto, address);

        shippingAddressRepository.save(address);

        cart.setShippingAddress(address);
        cartRepository.save(cart);

        return cartMapper.toDtoResponse(cart);
    }

    public List<ShippingAddressDto> getUserAddresses(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return shippingAddressMapper.toDtoList(shippingAddressRepository.findByUser(user));
    }

    public void deleteAddress(Long id, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        ShippingAddress address = shippingAddressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found"));

        if (!address.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("You cannot delete this address");
        }

        // Unlink from carts first
        List<Cart> carts = cartRepository.findByShippingAddress(address);
        for (Cart cart : carts) {
            cart.setShippingAddress(null);
            cartRepository.save(cart);
        }

        shippingAddressRepository .delete(address);
    }
}

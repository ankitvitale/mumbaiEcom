package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Cart;
import com.mumbaiE_com.Entity.CartItem;
import com.mumbaiE_com.Entity.Variant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    Optional<Object> findByCartAndVariant(Cart cart, Variant variant);
}

package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Cart;
import com.mumbaiE_com.Entity.ShippingAddress;
import com.mumbaiE_com.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Optional<Cart> findByUser(User user);

    List<Cart> findByShippingAddress(ShippingAddress address);
}

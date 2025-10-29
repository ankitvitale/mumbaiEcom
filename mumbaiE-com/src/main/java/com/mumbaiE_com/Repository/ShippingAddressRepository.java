package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.ShippingAddress;
import com.mumbaiE_com.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShippingAddressRepository extends JpaRepository<ShippingAddress,Long> {

    List<ShippingAddress> findByUser(User user);
}
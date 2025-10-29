package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Order;
import com.mumbaiE_com.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {


    List<Order> findByUserId(Long userId);



    List<Order> findByUser(User user);

    Optional<Object> findByRazorpayOrderId(String razorpayOrderId);
}
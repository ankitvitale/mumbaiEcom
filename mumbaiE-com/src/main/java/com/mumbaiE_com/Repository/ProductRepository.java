package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}

package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Banner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BannerRepository extends JpaRepository<Banner, Long> {
    Optional<Banner> findByCategoryIgnoreCase(String category);
    Optional<Banner> findByProductId(Long productId);



}
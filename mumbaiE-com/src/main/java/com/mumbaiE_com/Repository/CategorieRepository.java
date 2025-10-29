package com.mumbaiE_com.Repository;

import com.mumbaiE_com.Entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategorieRepository extends JpaRepository<Categories,Long> {

    Optional<Categories> findByCategoryNameIgnoreCase(String category);
}
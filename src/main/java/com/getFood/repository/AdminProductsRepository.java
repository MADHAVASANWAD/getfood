package com.getFood.repository;

import com.getFood.entity.AdminProduct;
import com.getFood.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdminProductsRepository extends JpaRepository<AdminProduct, Long> {

    @Query("FROM AdminProduct  WHERE LOWER(name) like %:n%")
    List<AdminProduct> findByName(@Param("n") String name);

    @Query("FROM AdminProduct  WHERE LOWER(CONCAT(name,quantity,description,category,price)) like %:n%")
    List<AdminProduct> findBySearch(@Param("n") String search);

    @Query("FROM AdminProduct ORDER BY price ")
    List<AdminProduct> findByLowtoHighPrice();

    @Query("FROM AdminProduct ORDER BY price DESC")
    List<AdminProduct> findByHightoLowPrice();
}

package com.getFood.repository;

import com.getFood.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {

    @Query("FROM Food  WHERE LOWER(name) like %:n%")
    List<Food> findByName(@Param("n") String name);

}

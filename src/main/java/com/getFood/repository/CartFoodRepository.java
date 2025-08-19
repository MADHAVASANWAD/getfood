package com.getFood.repository;

import com.getFood.entity.CartFood;
import com.getFood.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartFoodRepository extends JpaRepository<CartFood, Long> {
    List<CartFood> findByUserid(long id);
    CartFood findByUseridAndFoodid(long userid,long foodid);

    void deleteByUserid(Long id);
}

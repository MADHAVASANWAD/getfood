package com.getFood.repository;

import com.getFood.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Orders, String> {
    List<Orders> findByCustomername(String customername);

    @Query("FROM Orders WHERE LOWER(CONCAT(orderid,customername,foodname,paymentmethod,deliveryaddress,orderstatus)) LIKE %:s% ")
    List<Orders> findBySearch(@Param("s") String search);

}


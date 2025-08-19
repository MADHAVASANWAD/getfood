package com.getFood.repository;

import com.getFood.entity.AdminOrders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminOrdersRepository extends JpaRepository<AdminOrders,Long> {
}

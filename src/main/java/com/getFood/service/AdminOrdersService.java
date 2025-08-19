package com.getFood.service;

import com.getFood.entity.AdminOrders;
import com.getFood.repository.AdminOrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminOrdersService {

    @Autowired
    private AdminOrdersRepository adminOrdersRepository;

}

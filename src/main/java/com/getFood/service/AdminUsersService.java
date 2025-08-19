package com.getFood.service;

import com.getFood.repository.AdminUsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminUsersService {

    @Autowired
    private AdminUsersRepository adminUsersRepository;


}

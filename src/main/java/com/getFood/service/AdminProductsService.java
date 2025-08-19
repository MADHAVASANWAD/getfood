package com.getFood.service;

import com.getFood.entity.AdminProduct;
import com.getFood.entity.AdminProductDTO;
import com.getFood.entity.FoodDTO;
import com.getFood.repository.AdminProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class AdminProductsService {

    @Autowired
    private AdminProductsRepository adminProductsRepository;


    public String addProduct(AdminProductDTO adminProductDTO) {

        AdminProduct add = new AdminProduct();
        add.setName(adminProductDTO.getName());
        add.setDescription(adminProductDTO.getDescription());
        add.setCategory(adminProductDTO.getCategory());
        add.setPrice(adminProductDTO.getPrice());
        add.setQuantity(adminProductDTO.getQuantity());

        try {
            byte[] bytes = adminProductDTO.getImage().getBytes();
            System.out.println("inside add product");
            add.setFoodimg(bytes);
            adminProductsRepository.save(add);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        return "redirect:/admin/adminproducts";
    }


    public String updateProduct(AdminProductDTO adminProductDTO) {

        AdminProduct add = adminProductsRepository.findById(adminProductDTO.getId()).orElseThrow(() -> new IllegalArgumentException("product not found with this id "));
        System.out.println("inside update product");
        add.setName(adminProductDTO.getName());
        add.setDescription(adminProductDTO.getDescription());
        add.setPrice(adminProductDTO.getPrice());
        add.setQuantity(adminProductDTO.getQuantity());

        try {
            byte[] bytes = adminProductDTO.getImage().getBytes();
            System.out.println("inside Update product");
            add.setFoodimg(bytes);
            adminProductsRepository.save(add);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        return "redirect:/admin/adminproducts";
    }

    public String deleteProduct(long id) {
        adminProductsRepository.deleteById(id);
        return "redirect:/admin/adminproducts";
    }


    public List<AdminProduct> GetAllProducts() {
        return adminProductsRepository.findAll();
    }

    public FoodDTO viewFood(long id) {
        Optional<AdminProduct> byId = adminProductsRepository.findById(id);
        FoodDTO foodDTO = null;
        if (byId.isPresent()) {
            foodDTO = new FoodDTO();
            foodDTO.setId(byId.get().getId());
            foodDTO.setName(byId.get().getName());
            foodDTO.setDescription(byId.get().getDescription());
            foodDTO.setPrice(byId.get().getPrice());
            foodDTO.setQuantity(byId.get().getQuantity());
            foodDTO.setCategory(byId.get().getCategory());
            foodDTO.setBase64image(Base64.getEncoder().encodeToString(byId.get().getFoodimg()));
        }
        return foodDTO;
    }


    public List<FoodDTO> Search(String search) {
        List<AdminProduct> foodlist = adminProductsRepository.findBySearch(search);
        List<FoodDTO> flist = new ArrayList<>();

        for (AdminProduct a : foodlist) {
            FoodDTO foodDTO = new FoodDTO();
            foodDTO.setId(a.getId());
            foodDTO.setName(a.getName());
            foodDTO.setDescription(a.getDescription());
            foodDTO.setPrice(a.getPrice());
            foodDTO.setQuantity(a.getQuantity());
            foodDTO.setCategory(a.getCategory());
            foodDTO.setBase64image(Base64.getEncoder().encodeToString(a.getFoodimg()));
            flist.add(foodDTO);
        }
        return flist;

    }
}

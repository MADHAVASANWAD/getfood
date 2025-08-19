package com.getFood.service;

import com.getFood.entity.AdminProduct;
import com.getFood.entity.FoodDTO;
import com.getFood.repository.AdminProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Service
public class FoodService {


    @Autowired
    private AdminProductsRepository adminProductsRepository;

    private List<FoodDTO> foodDTOList;
    private List<AdminProduct> flist;
    private String name = "all";


    public List<FoodDTO> LowtoHigh() {
        List<FoodDTO> foodDTOList = new ArrayList<>();
        List<AdminProduct> flist = adminProductsRepository.findByLowtoHighPrice();

        for (AdminProduct f : flist) {
            FoodDTO fdto = new FoodDTO();
            fdto.setId(f.getId());
            fdto.setName(f.getName());
            fdto.setPrice(f.getPrice());
            fdto.setDescription(f.getDescription());
            fdto.setBase64image(Base64.getEncoder().encodeToString(f.getFoodimg()));
            foodDTOList.add(fdto);
        }
        return foodDTOList;
    }

    public List<FoodDTO> HightoLow() {
        List<FoodDTO> foodDTOList = new ArrayList<>();
        List<AdminProduct> flist = adminProductsRepository.findByHightoLowPrice();

        for (AdminProduct f : flist) {
            FoodDTO fdto = new FoodDTO();
            fdto.setId(f.getId());
            fdto.setName(f.getName());
            fdto.setPrice(f.getPrice());
            fdto.setDescription(f.getDescription());
            fdto.setBase64image(Base64.getEncoder().encodeToString(f.getFoodimg()));
            foodDTOList.add(fdto);
        }
        return foodDTOList;
    }

    public List<FoodDTO> AllFood() {
        foodDTOList = new ArrayList<>();
        List<AdminProduct> foodList = adminProductsRepository.findAll();
        for (AdminProduct f : foodList) {
            FoodDTO fdto = new FoodDTO();
            fdto.setId(f.getId());
            fdto.setName(f.getName());
            fdto.setPrice(f.getPrice());
            fdto.setDescription(f.getDescription());
            fdto.setBase64image(Base64.getEncoder().encodeToString(f.getFoodimg()));
            foodDTOList.add(fdto);
        }
        return foodDTOList;
    }

    public List<FoodDTO> menu() {
        if (name.equalsIgnoreCase("all")) {
            foodDTOList = new ArrayList<>();
            List<AdminProduct> foodList = adminProductsRepository.findAll();
            for (AdminProduct f : foodList) {
                FoodDTO fdto = new FoodDTO();
                fdto.setId(f.getId());
                fdto.setName(f.getName());
                fdto.setPrice(f.getPrice());
                fdto.setDescription(f.getDescription());
                fdto.setBase64image(Base64.getEncoder().encodeToString(f.getFoodimg()));
                foodDTOList.add(fdto);
            }
            return foodDTOList;
        }
        return foodDTOList;

    }

    public AdminProduct Updatefood(long id, Map<String, MultipartFile> img) {
        AdminProduct f = adminProductsRepository.findById(id).orElseThrow();
        try {
            for (Map.Entry<String, MultipartFile> i : img.entrySet()) {
                MultipartFile m = i.getValue();
                byte[] bytes = m.getBytes();
                f.setFoodimg(bytes);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return adminProductsRepository.save(f);
    }
}

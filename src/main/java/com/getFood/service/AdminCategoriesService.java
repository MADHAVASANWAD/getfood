package com.getFood.service;

import com.getFood.entity.AdminCategories;
import com.getFood.repository.AdminCategoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminCategoriesService {

    @Autowired
    private AdminCategoriesRepository adminCategoriesRepository;


    public List<AdminCategories> getAllCategories() {
        return adminCategoriesRepository.findAll();
    }

    public String addCategory(AdminCategories category) {
        Optional<AdminCategories> byName = Optional.ofNullable(adminCategoriesRepository.findByName(category.getName()));

        if (byName.isEmpty()) {
            AdminCategories adminCategories = new AdminCategories();
            adminCategories.setName(category.getName());
            adminCategories.setDescription(category.getDescription());
            adminCategoriesRepository.save(adminCategories);
        }
        return "redirect:/admin/admincategories";
    }

    public String updateCategory(AdminCategories category) {
        Optional<AdminCategories> byName = adminCategoriesRepository.findById(category.getId());

        if (byName.isPresent()) {
            AdminCategories adminCategories = byName.get();
            adminCategories.setName(category.getName());
            adminCategories.setDescription(category.getDescription());
            adminCategoriesRepository.save(adminCategories);
        }
        return "redirect:/admin/admincategories";
    }


    public String deleteCatetgory(long id) {
        adminCategoriesRepository.deleteById(id);
        return "redirect:/admin/admincategories";
    }


}

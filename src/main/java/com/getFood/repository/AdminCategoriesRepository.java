package com.getFood.repository;

import com.getFood.entity.AdminCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdminCategoriesRepository extends JpaRepository<AdminCategories,Long> {

    @Query("from AdminCategories where name like ':n'")
    AdminCategories findByName(@Param("n") String name);
}

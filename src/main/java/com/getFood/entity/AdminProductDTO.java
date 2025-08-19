package com.getFood.entity;

import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminProductDTO {
    private Long id;
    private String name;
    private String description;
    private String category;
    private Integer quantity;
    private Double price;
    private MultipartFile image;

}

package com.getFood.entity;

import jakarta.persistence.Lob;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FoodDTO {

    private long id;
    private String name;
    private String description;
    private double price;
    private byte[] foodimg;
    private String base64image;
    private int quantity;
    private String category;



}

package com.getFood.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    private String orderid;

    @Column(length = 50)
    private String customername;

    @Column(length = 50)
    private String foodname;

    @Column(length = 5)
    private long foodquantity;

    @Column(length = 10)
    private double foodprice;

    @Column(length = 50)
    private String paymentmethod;

    @Column(length = 20)
    private double totalamount;

    @Column(length = 100)
    private String deliveryaddress;

    @Column(length = 10)
    private String orderstatus; // e.g., PENDING, CONFIRMED, DELIVERED, CANCELLED

    @Column(length = 20)
    private LocalDateTime orderdate;

    @Column(length = 20)
    private LocalDateTime deliverydate;

}

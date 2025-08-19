package com.getFood.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String fullname;

    @Column(length = 150)
    private String email;

    @Column(length = 10)
    private Long phone;

    @Column(length = 200)
    private String address;

    @Column(length = 10)
    private Integer pincode;

    @Column(length = 100)
    private String username;

    @Column(length = 150)
    private String password;

    @Column(length = 80 )
    private String role;

    @Value("true")
    private boolean enabled;

    @Lob
    private byte[] profile;
}
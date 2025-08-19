package com.getFood.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Long id;
    private String fullname;
    private String email;
    private Long phone;
    private String address;
    private Integer pincode;
    private String username;
    private String password;
    private String role;
    private boolean enabled;
    private byte[] profile;
    private String profilebase64;
    private MultipartFile profile2;

}

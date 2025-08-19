package com.getFood.service;

import com.getFood.entity.User;
import com.getFood.entity.UserDTO;
import com.getFood.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerUser(UserDTO u) {
        User user = new User();
        String str = "/img/blankProfile.jpg";
        user.setPassword(passwordEncoder.encode(u.getPassword()));
        user.setEnabled(true);
        user.setRole("ROLE_USER");
        if (u.getProfilebase64() == null || u.getProfilebase64().isEmpty()) {
            user.setProfile(str.getBytes());
        }
        user.setFullname(u.getFullname());
        user.setEmail(u.getEmail());
        user.setAddress(u.getAddress());
        user.setUsername(u.getUsername());
        user.setPhone(u.getPhone());
        user.setPincode(u.getPincode());

        userRepository.save(user);
        return "Login";
    }

    public String updateProfile(UserDTO user) {
        User user1 = userRepository.findById(user.getId()).orElseThrow(() -> new IllegalArgumentException("user not found with this id : " + user.getId()));
        System.out.println("user  id from findbyid : " + user1.getId());
        if (!user.getPassword().isEmpty()) {
            user1.setPassword(passwordEncoder.encode(user.getPassword()));
        } else if (!user.getAddress().isEmpty()) {
            user1.setAddress(user.getAddress());
        } else if (!user.getEmail().isEmpty()) {
            user1.setEmail(user.getEmail());
        } else if (user.getPincode() != null) {
            user1.setPincode(user.getPincode());
        } else if (!user.getFullname().isEmpty()) {
            user1.setFullname(user.getFullname());
        }

        if (!user.getProfile2().isEmpty()) {
            try {
                user1.setProfile(user.getProfile2().getBytes());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        userRepository.save(user1);
        return "redirect:/user/profile";
    }


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public String adminRegister(UserDTO u) {
        User user = new User();
        user.setFullname(u.getFullname());
        user.setEmail(u.getEmail());
        user.setAddress(u.getAddress());
        user.setUsername(u.getUsername());
        user.setPassword(passwordEncoder.encode(u.getPassword()));
        user.setEnabled(true);
        user.setRole(u.getRole());
        try {
            user.setProfile(u.getProfile2().getBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        user.setPhone(u.getPhone());
        user.setPincode(u.getPincode());

        userRepository.save(user);
        return "redirect:/admin/adminusers";
    }

    public UserDTO profile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        UserDTO u = new UserDTO();
        u.setFullname(user.getFullname());
        u.setProfilebase64(Base64.getEncoder().encodeToString(user.getProfile()));
        u.setId(user.getId());
        u.setEmail(user.getEmail());
        u.setAddress(user.getAddress());
        u.setPhone(user.getPhone());
        u.setPincode(user.getPincode());
        u.setUsername(user.getUsername());

        return u;
    }
}

package com.getFood.controller;

import com.getFood.entity.AdminProduct;
import com.getFood.entity.User;
import com.getFood.repository.UserRepository;
import com.getFood.service.FoodService;
import com.getFood.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/restapi")
public class RestApis {



    // This is for Testing purpose to check All APIs  are working  or not  using POSTMAN 

    @Autowired
    private FoodService foodService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;


    @PatchMapping("/patch/{id}")
    public ResponseEntity<AdminProduct> insertFood(@PathVariable long id, @RequestParam Map<String, MultipartFile> m) {
        AdminProduct f = foodService.Updatefood(id, m);
        return ResponseEntity.ok(f);
    }

    @PatchMapping("/patch/profile/{id}")
    public ResponseEntity<User> patchProfile(@PathVariable long id, @RequestParam Map<String, MultipartFile> m) {
        Optional<User> byId = userRepository.findById(id);

        try {
            for (Map.Entry<String, MultipartFile> x : m.entrySet()) {
                MultipartFile s = x.getValue();
                byte[] bytes = s.getBytes();
                byId.get().setProfile(bytes);
                userRepository.save(byId.get());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.ok(byId.get());
    }


//    @PostMapping("/register")
//    public String registerUser(@RequestBody User user) {
//        return userService.registerUser(user);
//    }

    @GetMapping("/getall")
    public List<User> getall() {
        return userService.getAllUsers();
    }


}

package com.getFood.controller;

import com.getFood.entity.FoodDTO;
import com.getFood.entity.Orders;
import com.getFood.entity.UserDTO;
import com.getFood.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class ApiController {

    @Autowired
    private FoodService foodService;

    @Autowired
    private CartFoodService cartFoodService;

    @Autowired
    private AdminProductsService adminProductsService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/filter/Low-High")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getFoodByLowtoHigh(Model model) {
        List<FoodDTO> flist = foodService.LowtoHigh();
        model.addAttribute("fooditems", flist);
        return "Menu";
    }

    @GetMapping("/filter/High-Low")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getFoodByHightoLow(Model model) {
        List<FoodDTO> flist = foodService.HightoLow();
        model.addAttribute("fooditems", flist);
        return "Menu";
    }

    @GetMapping("/filter/all")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getAllFood(Model model) {
        List<FoodDTO> flist = foodService.AllFood();
        model.addAttribute("fooditems", flist);
        return "Menu";
    }

    @GetMapping("/cart/insert/{id}")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String insertCartFood(@PathVariable long id) {
        return cartFoodService.addToCart(id);
    }

    @GetMapping("/increaseQuantity/{id}")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String increaseByOne(@PathVariable long id) {
        return cartFoodService.increaseByOne(id);
    }

    @GetMapping("/decreaseQuantity/{id}")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String decreaseByOne(@PathVariable long id) {
        return cartFoodService.decreaseByOne(id);
    }

    @GetMapping("/removeCartFood/{id}")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String removeCartFoodById(@PathVariable long id) {
        return cartFoodService.deleteCartFood(id);
    }

    @GetMapping("/view/{id}")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String viewFood(@PathVariable long id, Model model) {
        FoodDTO f = adminProductsService.viewFood(id);
        model.addAttribute("item", f);
        return "viewfood";
    }


    @GetMapping("/profile")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String profile(Model model) {
        UserDTO u = userService.profile();
        model.addAttribute("user", u);
        model.addAttribute("updateuser", new UserDTO());
        return "UserProfile";
    }


    @PostMapping("/submit-payment")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String insertOrder(@RequestParam String method, @RequestParam String address) {
        return orderService.insertOrder(method, address);
    }

    @PostMapping("/profile/update")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String updateProfile(@ModelAttribute UserDTO user) {
        return userService.updateProfile(user);
    }


    @PostMapping("/search")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String filterbar(@RequestParam String search, Model model) {
        List<FoodDTO> search1 = adminProductsService.Search(search);
        model.addAttribute("fooditems", search1);
        return "Menu";
    }


}

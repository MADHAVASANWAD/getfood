package com.getFood.controller;

import com.getFood.entity.*;
import com.getFood.service.CartFoodService;
import com.getFood.service.FoodService;
import com.getFood.service.OrderService;
import com.getFood.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
public class pageController {
    @Autowired
    private FoodService foodService;

    @Autowired
    private CartFoodService cartFoodService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;


    @GetMapping("/home")
    public String getHomePage() {
        return "Home";
    }

    @GetMapping("/signin")
    public String getLoginPage() {
        return "Login";
    }

    @GetMapping("/register")
    public String getRegisterPage(Model model) {
        model.addAttribute("user", new UserDTO());
        return "Register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserDTO user) {
        return userService.registerUser(user);
    }

    @GetMapping("/user/menu")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getMenuPage(Model model) {
        List<FoodDTO> foodList = foodService.menu();
        model.addAttribute("fooditems", foodList);
        return "Menu";
    }

    @GetMapping("/base")
    public String getBasePage() {
        return "base";
    }

    @GetMapping("/user/cart")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getCartPage(Model model) {
        List<CartFood> cartfoodList = cartFoodService.getAllCartFoodByUserId();
        model.addAttribute("cartfoods", cartfoodList);
        double finalTotalPrice = cartFoodService.getFinalTotalPrice();
        model.addAttribute("finalprice", finalTotalPrice);
        return "CartPage";
    }

    @GetMapping("/user/procced")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String getCheckoutPage(Model model) {
        double finalTotalPrice = cartFoodService.getFinalTotalPrice();
        model.addAttribute("orders",new Orders());
        model.addAttribute("finalprice", finalTotalPrice);
        return "checkoutPage";
    }

    @GetMapping("/orderplaced")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String orderPlaced() {
        return "orderplaced";
    }

    @GetMapping("/myorders")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String myOrders(Model model) {
        List<Orders> allOrders = orderService.getOrderByUserId();
        List<Orders> all =  allOrders.stream().sorted(Comparator.comparing(Orders::getOrderdate,Comparator.reverseOrder())).toList();
        model.addAttribute("myorders",all);
        return "myorders";
    }

}

package com.getFood.adminController;

import com.getFood.entity.*;
import com.getFood.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminApiController {

    @Autowired
    private AdminProductsService adminProductsService;

    @Autowired
    private AdminCategoriesService adminCategoriesService;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;


    // Product---------------------------------------------
    @PostMapping("/adminAddProduct")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String addNewProduct(@ModelAttribute AdminProductDTO adminProductDTO) {
        return adminProductsService.addProduct(adminProductDTO);
    }

    @PostMapping("/product/update")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String updateProduct(@ModelAttribute AdminProductDTO adminProductDTO) {
        return adminProductsService.updateProduct(adminProductDTO);
    }

    @GetMapping("/product/delete/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String DeleteProduct(@PathVariable long id) {
        return adminProductsService.deleteProduct(id);
    }


    // Category --------------------------------------------
    @PostMapping("/addCategory")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String addCategory(@ModelAttribute AdminCategories category) {
        return adminCategoriesService.addCategory(category);
    }

    @PostMapping("/updateCategory")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String updateCategory(@ModelAttribute AdminCategories category) {
        return adminCategoriesService.updateCategory(category);
    }

    @GetMapping("/delete/category/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteCategory(@PathVariable long id) {
        return adminCategoriesService.deleteCatetgory(id);
    }

    // Users --------------------------------------------------

    @PostMapping("/adminregister")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String adminregister(@ModelAttribute("user") UserDTO user) {
        return userService.adminRegister(user);
    }

    @GetMapping("/getallUsers")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getallUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "/adminusers";
    }
    // Orders -------------------------------------------------


    @PostMapping("/update/orderStatus")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String updateOrderStatus(@RequestParam String orderid, @RequestParam String orderstatus) {
        return orderService.updateOrder(orderid, orderstatus);
    }


    // Admin Profile ----------------------------------------------

    @GetMapping("/adminprofile")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String profile(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setFullname(user.getFullname());
        dto.setEmail(user.getEmail());
        dto.setAddress(user.getAddress());
        dto.setPhone(user.getPhone());
        dto.setPincode(user.getPincode());
        dto.setProfilebase64(Base64.getEncoder().encodeToString(user.getProfile()));
        dto.setUsername(user.getUsername());
        model.addAttribute("admin", dto);
        return "adminprofile";
    }

    @PostMapping("/filter/orders")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String filterOrders(@RequestParam String search, Model model) {
        List<Orders> olist = orderService.Search(search);
        List<Orders> all = olist.stream().sorted(Comparator.comparing(Orders::getOrderdate,Comparator.reverseOrder())).toList();
        model.addAttribute("orders", all);
        int totalorders = olist.size();
        int totalpendings = (int) olist.stream().filter(o -> o.getOrderstatus().equals("PENDING")).count();
        int totaldelivered = (int) olist.stream().filter(o -> o.getOrderstatus().equals("DELIVERED")).count();
        model.addAttribute("totalorders", totalorders);
        model.addAttribute("totalPendings", totalpendings);
        model.addAttribute("totaldelivered", totaldelivered);
        return "adminorders";
    }


}

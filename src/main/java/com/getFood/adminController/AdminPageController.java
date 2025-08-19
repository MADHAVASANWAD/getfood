package com.getFood.adminController;

import com.getFood.entity.*;
import com.getFood.repository.AdminProductsRepository;
import com.getFood.service.AdminCategoriesService;
import com.getFood.service.AdminProductsService;
import com.getFood.service.OrderService;
import com.getFood.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminPageController {

    @Autowired
    private AdminProductsService adminProductsService;

    @Autowired
    private AdminCategoriesService adminCategoriesService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;


    @GetMapping("/adminhome")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminHomePage() {
        return "adminhome";
    }

    @GetMapping("/adminbase")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminBasePage() {
        return "adminbase";
    }

    @GetMapping("/admincategories")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminCategoriesPage(Model model) {
        List<AdminCategories> adminCategories = adminCategoriesService.getAllCategories();
        model.addAttribute("adminCategories", new AdminCategories());
        model.addAttribute("categories", adminCategories);
        return "admincategories";
    }

    @GetMapping("/adminorders")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminOrdersPage(Model model) {
        List<Orders> allorders = orderService.getAllOrders();
        List<Orders> all = allorders.stream().sorted(Comparator.comparing(Orders::getOrderdate,Comparator.reverseOrder())).toList();
        model.addAttribute("orders", all);
        int totalorders = allorders.size();
        int totalpendings = (int) allorders.stream().filter(o -> o.getOrderstatus().equals("PENDING")).count();
        int totaldelivered = (int) allorders.stream().filter(o -> o.getOrderstatus().equals("DELIVERED")).count();
        model.addAttribute("totalorders", totalorders);
        model.addAttribute("totalPendings", totalpendings);
        model.addAttribute("totaldelivered", totaldelivered);
        return "adminorders";
    }

    @GetMapping("/adminusers")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminUsersPage(Model model) {
        model.addAttribute("user", new UserDTO());
        List<User> allUsers = userService.getAllUsers();
        model.addAttribute("users", allUsers);
        return "adminusers";
    }

    @GetMapping("/adminproducts")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminProductsPage(Model model) {
        List<AdminProduct> productList = adminProductsService.GetAllProducts();
        List<AdminCategories> c = adminCategoriesService.getAllCategories();
        model.addAttribute("categories", c);
        model.addAttribute("adminProductDTO", new AdminProductDTO());
        model.addAttribute("products", productList);
        return "adminProducts";
    }
}

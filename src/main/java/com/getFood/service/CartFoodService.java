package com.getFood.service;

import com.getFood.entity.AdminProduct;
import com.getFood.entity.CartFood;
import com.getFood.entity.User;
import com.getFood.repository.AdminProductsRepository;
import com.getFood.repository.CartFoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartFoodService {

    @Autowired
    private CartFoodRepository cartFoodRepository;

    @Autowired
    private AdminProductsRepository foodRepository;

    public String addToCart(long foodid) {

        AdminProduct food = foodRepository.findById(foodid).orElseThrow(() -> new IllegalArgumentException("food not found with this id"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        Optional<CartFood> cartFoodCheck = Optional.ofNullable(cartFoodRepository.findByUseridAndFoodid(user.getId(), foodid));
        if (cartFoodCheck.isPresent()) {
            cartFoodCheck.get().setQuantity(cartFoodCheck.get().getQuantity() + 1);
            cartFoodCheck.get().setTotalprice(cartFoodCheck.get().getTotalprice() + cartFoodCheck.get().getPrice());
            cartFoodRepository.save(cartFoodCheck.get());
            return "redirect:/user/cart";
        } else {
            CartFood cf = new CartFood();
            cf.setUserid(user.getId());
            System.out.println("user id : " + user.getId());
            cf.setFoodid(foodid);
            System.out.println("food id : " + foodid);
            cf.setName(food.getName());
            cf.setPrice(food.getPrice());
            cf.setQuantity(1);
            cf.setTotalprice(food.getPrice());
            cartFoodRepository.save(cf);
            System.out.println("object : " + cf.toString());
            return "redirect:/user/cart";
        }
    }


    public List<CartFood> getAllCartFoodByUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        List<CartFood> cartFood = cartFoodRepository.findByUserid(user.getId());
        return cartFood;
    }

    public String increaseByOne(long id) {
        CartFood ct = cartFoodRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("record not found with this id"));
        ct.setQuantity(ct.getQuantity() + 1);
        ct.setTotalprice(ct.getTotalprice() + ct.getPrice());
        cartFoodRepository.save(ct);
        return "redirect:/user/cart";
    }

    public String decreaseByOne(long id) {
        CartFood ct = cartFoodRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("record not found with this id"));

        if (ct.getQuantity() > 1) {
            ct.setQuantity(ct.getQuantity() - 1);
            ct.setTotalprice(ct.getTotalprice() - ct.getPrice());
            cartFoodRepository.save(ct);
        }
        return "redirect:/user/cart";
    }

    public String deleteCartFood(long id) {
        cartFoodRepository.deleteById(id);
        return "redirect:/user/cart";
    }

    public double getFinalTotalPrice() {
        List<CartFood> all = getAllCartFoodByUserId();
        double finalPrice = 0;
        for (CartFood c : all) {
            finalPrice += c.getTotalprice();
        }
        return finalPrice;
    }


}

package com.getFood.service;

import com.getFood.entity.CartFood;
import com.getFood.entity.Orders;
import com.getFood.entity.User;
import com.getFood.repository.CartFoodRepository;
import com.getFood.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {

    LocalDateTime localDate;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartFoodRepository cartFoodRepository;


    @Transactional
    public String insertOrder(String m, String a) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        List<CartFood> cartFoods = cartFoodRepository.findByUserid(user.getId());

        for (CartFood c : cartFoods) {
            Orders orders1 = new Orders();
            orders1.setCustomername(user.getFullname());
            orders1.setOrderstatus("PENDING");
            orders1.setOrderdate(localDate.now());
            orders1.setDeliverydate(localDate.now().plusDays(4));
            orders1.setFoodname(c.getName());
            if (!a.isEmpty()) {
                orders1.setDeliveryaddress(a);
            } else {
                orders1.setDeliveryaddress(user.getAddress());
            }
            orders1.setPaymentmethod(m);
            orders1.setTotalamount(c.getTotalprice());
            orders1.setFoodquantity(c.getQuantity());
            orders1.setFoodprice(c.getPrice());

            orderRepository.save(orders1);
            cartFoodRepository.deleteByUserid(user.getId());
        }
        return "redirect:/orderplaced";
    }

    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Orders> getOrderByUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();
        List<Orders> orders = orderRepository.findByCustomername(user.getFullname());
        return orders;
    }

    public String updateOrder(String orderid, String orderstatus) {
        Optional<Orders> order1 = orderRepository.findById(orderid);
        if (order1.isPresent()) {
            order1.get().setOrderstatus(orderstatus);
            orderRepository.save(order1.get());
        }
        return "redirect:/admin/adminorders";
    }

    public String deleteOrder(String id) {
        orderRepository.deleteById(id);
        return "redirect:/adminorders";
    }


    public List<Orders> Search(String search) {
        return orderRepository.findBySearch(search);
    }




}

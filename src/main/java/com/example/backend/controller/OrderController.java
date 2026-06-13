package com.example.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.backend.dto.OrderRequestDto;
import com.example.backend.entity.Order;
import com.example.backend.service.OrderService;
import com.example.backend.util.JwtUtil;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // PLACE ORDER
    @PostMapping
    public Order placeOrder(
            @RequestBody OrderRequestDto dto,
            @RequestHeader("Authorization") String token
    ) {

        // REMOVE Bearer
        String jwt = token.substring(7);

        // EXTRACT EMAIL
        String email = JwtUtil.extractEmail(jwt);

        // SET EMAIL
        dto.setUserEmail(email);

        return orderService.placeOrder(dto);
    }

    // GET ALL ORDERS
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // GET USER ORDERS
    @GetMapping("/user/{email}")
    public List<Order> getUserOrders(@PathVariable String email) {
        return orderService.getUserOrders(email);
    }
}
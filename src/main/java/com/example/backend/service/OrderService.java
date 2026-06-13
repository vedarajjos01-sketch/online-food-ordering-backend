package com.example.backend.service;

import java.util.List;

import com.example.backend.dto.OrderRequestDto;
import com.example.backend.entity.Order;

public interface OrderService {

    Order placeOrder(OrderRequestDto dto);

    // 🔥 NEW
    Order saveOrder(Order order);

    List<Order> getAllOrders();

    List<Order> getUserOrders(String email);
}
package com.example.backend.service.impl;

import com.example.backend.dto.OrderItemDto;
import com.example.backend.dto.OrderRequestDto;
import com.example.backend.entity.Order;
import com.example.backend.entity.OrderItem;
import com.example.backend.repository.OrderRepository;
import com.example.backend.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order placeOrder(OrderRequestDto dto) {

        Order order = new Order();

        order.setUserEmail(dto.getUserEmail());
        order.setTotal(dto.getTotal());
        order.setStatus("SUCCESS");

        List<OrderItem> items = new ArrayList<>();

        if (dto.getItems() != null) {

            for (OrderItemDto itemDto : dto.getItems()) {

                OrderItem item = new OrderItem();

                item.setItemName(itemDto.getItemName());
                item.setQuantity(itemDto.getQuantity());
                item.setPrice(itemDto.getPrice());

                item.setOrder(order);

                items.add(item);
            }
        }

        order.setItems(items);

        return orderRepository.save(order);
    }

    // 🔥 NEW METHOD
    @Override
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getUserOrders(String email) {
        return orderRepository.findByUserEmail(email);
    }
}
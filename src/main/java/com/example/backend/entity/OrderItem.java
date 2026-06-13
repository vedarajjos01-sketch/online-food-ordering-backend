package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private int quantity;
    private double price;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonBackReference
    private Order order;

    public Long getId() { return id; }

    public String getItemName() { return itemName; }

    public int getQuantity() { return quantity; }

    public double getPrice() { return price; }

    public Order getOrder() { return order; }

    public void setId(Long id) { this.id = id; }

    public void setItemName(String itemName) { this.itemName = itemName; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void setPrice(double price) { this.price = price; }

    public void setOrder(Order order) { this.order = order; }
}
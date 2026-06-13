package com.example.backend.entity;


import jakarta.persistence.*;

@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    // getters
    public Long getId() { return id; }
    public int getQuantity() { return quantity; }
    public User getUser() { return user; }
    public Item getItem() { return item; }

    // setters
    public void setId(Long id) { this.id = id; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setUser(User user) { this.user = user; }
    public void setItem(Item item) { this.item = item; }
}
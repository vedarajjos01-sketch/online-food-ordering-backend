package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;
    private double total;
    private String status;
    private String paymentId;
    private String razorpayOrderId;
    private String address;
    private String phone;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<OrderItem> items;

    public Long getId() { return id; }

    public String getUserEmail() { return userEmail; }

    public double getTotal() { return total; }

    public String getStatus() { return status; }

    public String getPaymentId() { return paymentId; }

    public String getRazorpayOrderId() { return razorpayOrderId; }

    public String getAddress() { return address; }

    public String getPhone() { return phone; }

    public List<OrderItem> getItems() { return items; }

    public void setId(Long id) { this.id = id; }

    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public void setTotal(double total) { this.total = total; }

    public void setStatus(String status) { this.status = status; }

    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public void setAddress(String address) { this.address = address; }

    public void setPhone(String phone) { this.phone = phone; }

    public void setItems(List<OrderItem> items) { this.items = items; }
}
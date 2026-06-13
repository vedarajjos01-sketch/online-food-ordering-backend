package com.example.backend.dto;

import java.util.List;

import jakarta.validation.constraints.*;

public class OrderRequestDto {

    // ❌ REMOVE EMAIL VALIDATION
    private String userEmail;

    @NotNull(message = "Total is required")
    @Positive(message = "Total must be greater than 0")
    private Double total;

    @NotEmpty(message = "Items cannot be empty")
    private List<OrderItemDto> items;

    // GETTERS

    public String getUserEmail() {
        return userEmail;
    }

    public Double getTotal() {
        return total;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    // SETTERS

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }
}
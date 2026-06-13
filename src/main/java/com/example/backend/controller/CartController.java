package com.example.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.backend.entity.Cart;
import com.example.backend.entity.User;
import com.example.backend.entity.Item;
import com.example.backend.repository.CartRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.ItemRepository;
import com.example.backend.util.JwtUtil;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    private CartRepository repo;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ItemRepository itemRepository;

    // ADD TO CART (FIXED WITH JWT)
    @PostMapping
    public Cart addToCart(@RequestBody Cart cart,
                          @RequestHeader("Authorization") String token) {

        // 🔐 Extract user from token
        String jwt = token.substring(7);
        String email = JwtUtil.extractEmail(jwt);

        User user = userRepository.findByEmail(email).orElse(null);

        // 🍔 Get item from DB
        Item item = itemRepository.findById(cart.getItem().getId()).orElse(null);

        // 🔗 LINK EVERYTHING
        cart.setUser(user);
        cart.setItem(item);

        return repo.save(cart);
    }

    // GET CART ITEMS
    @GetMapping
    public List<Cart> getCartItems() {
        return repo.findAll();
    }

    // DELETE ITEM
    @DeleteMapping("/{id}")
    public void removeItem(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

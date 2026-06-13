package com.example.backend.controller;

import com.example.backend.entity.Item;

import com.example.backend.entity.User;
import com.example.backend.repository.ItemRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:3000")
public class ItemController {

    @Autowired
    private ItemRepository repo;

    @Autowired
    private UserRepository userRepository;

    // GET ALL ITEMS
    @GetMapping
    public List<Item> getAllItems() {
        return repo.findAll();
    }

    // ADMIN ADD ITEM (CLEAN FIX)
    @PostMapping("/admin")
    public Item addItem(
            @RequestBody Item item,
            @RequestHeader("Authorization") String token
    ) {

        // JWT CHECK
        String jwt = token.substring(7);
        String email = JwtUtil.extractEmail(jwt);

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null || !"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("ACCESS DENIED");
        }

        return repo.save(item);
    }

    // DELETE ITEM
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        repo.deleteById(id);
        return "Item Deleted Successfully";
    }
}
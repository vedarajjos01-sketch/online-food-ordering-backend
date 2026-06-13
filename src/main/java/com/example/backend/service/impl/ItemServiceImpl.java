package com.example.backend.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.entity.Item;
import com.example.backend.repository.ItemRepository;
import com.example.backend.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {
	
    @Autowired
    private ItemRepository repo;

    @Override
    public List<Item> getAllItems() {
        return repo.findAll();
    }

    @Override
    public Item addItem(Item item) {
        return repo.save(item);
    }

}

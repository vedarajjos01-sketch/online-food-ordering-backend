package com.example.backend.service;

import java.util.List;

import com.example.backend.entity.Item;

public interface ItemService {

    List<Item> getAllItems();

    Item addItem(Item item);
}

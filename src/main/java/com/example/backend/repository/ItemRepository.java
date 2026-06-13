package com.example.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
	
    List<Item> findByCategory_Id(int categoryId);

}



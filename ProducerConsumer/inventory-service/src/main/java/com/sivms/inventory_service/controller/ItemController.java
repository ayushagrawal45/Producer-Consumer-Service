package com.sivms.inventory_service.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.sivms.inventory_service.dto.ItemDTO;
import com.sivms.inventory_service.entity.Item;
import com.sivms.inventory_service.service.ItemService;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private  final ItemService itemService ;
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public Item createItem(@Valid @RequestBody ItemDTO dto) {
        return itemService.createItem(dto);
    }
    
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }
    
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }
}

package com.sivms.inventory_service.service;

import java.util.List;

import com.sivms.inventory_service.dto.ItemDTO;
import com.sivms.inventory_service.entity.Item;

public interface ItemService {
	Item createItem(ItemDTO dto);
    List<Item> getAllItems();
    Item getItemById(Long id);
}

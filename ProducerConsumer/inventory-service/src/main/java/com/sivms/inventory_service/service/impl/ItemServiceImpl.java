package com.sivms.inventory_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sivms.inventory_service.dto.ItemDTO;
import com.sivms.inventory_service.entity.Item;
import com.sivms.inventory_service.entity.Vendor;
import com.sivms.inventory_service.exception.ResourceNotFoundException;
import com.sivms.inventory_service.repository.ItemRepository;
import com.sivms.inventory_service.repository.VendorRepository;
import com.sivms.inventory_service.service.ItemService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
	
	private final ItemRepository itemRepository ;
	private final VendorRepository vendorRepository;

	public ItemServiceImpl(ItemRepository itemRepository,
            VendorRepository vendorRepository) {
this.itemRepository = itemRepository;
this.vendorRepository = vendorRepository;
}
	@Override
	public Item createItem(ItemDTO dto) {
		Vendor vendor = vendorRepository.findById(dto.getVendorId())
				.orElseThrow(()-> new ResourceNotFoundException("Vendor not found"));
		Item item = new Item();
		item.setItemName(dto.getItemName());
		item.setQuantity(dto.getQuantity());
		item.setPrice(dto.getPrice());
		item.setVendor(vendor);
		
		return itemRepository.save(item);
	}

	@Override
	public List<Item> getAllItems() {
		return itemRepository.findAll();
	}

	@Override
	public Item getItemById(Long id) {
		return itemRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Item not found"));
	}

}

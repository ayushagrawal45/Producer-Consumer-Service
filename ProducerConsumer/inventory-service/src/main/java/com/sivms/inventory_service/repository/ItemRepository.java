package com.sivms.inventory_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sivms.inventory_service.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

}

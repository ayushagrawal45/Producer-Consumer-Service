package com.inventory.consumer_service.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.inventory.consumer_service.dto.ItemResponse;

@RestController
@RequestMapping("/consumer/api")
@RequiredArgsConstructor
public class InventoryConsumerController {

    private final RestTemplate restTemplate;
    public InventoryConsumerController(RestTemplate restTemplate) {
    	this.restTemplate=restTemplate;
    }
    private static final String INVENTORY_SERVICE_URL =
            "http://localhost:8080/api/items";

    @GetMapping("/items")
    public ItemResponse[] getItemsFromInventoryService() {

        return restTemplate.getForObject(
                INVENTORY_SERVICE_URL,
                ItemResponse[].class
        );
    }
}

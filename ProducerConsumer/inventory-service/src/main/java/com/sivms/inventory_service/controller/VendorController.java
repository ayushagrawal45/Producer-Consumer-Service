package com.sivms.inventory_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sivms.inventory_service.dto.VendorDTO;
import com.sivms.inventory_service.entity.Vendor;
import com.sivms.inventory_service.service.VendorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vendors")
@RequiredArgsConstructor
public class VendorController {
	
	private final  VendorService vendorService ;
	public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }
	
	@PostMapping
	public Vendor createVendor(@Valid @RequestBody VendorDTO dto) {
		return vendorService.createVendor(dto);
	}
	
	@GetMapping
	public List<Vendor> getAllVendors(){
		return vendorService.getAllVendors();
	}
}

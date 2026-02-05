package com.sivms.inventory_service.service;

import java.util.List;

import com.sivms.inventory_service.dto.VendorDTO;
import com.sivms.inventory_service.entity.Vendor;

public interface VendorService {
	Vendor createVendor(VendorDTO dto);
    List<Vendor> getAllVendors();
    Vendor getVendorById(Long id);
}

package com.sivms.inventory_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sivms.inventory_service.dto.VendorDTO;
import com.sivms.inventory_service.entity.Vendor;
import com.sivms.inventory_service.exception.ResourceNotFoundException;
import com.sivms.inventory_service.repository.VendorRepository;
import com.sivms.inventory_service.service.VendorService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class VendorServiceImpl implements VendorService {
	
	private final VendorRepository vendorRepository ;
	public VendorServiceImpl(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }
	@Override
	public Vendor createVendor(VendorDTO dto) {

		 
		Vendor vendor = new Vendor();
		vendor.setName(dto.getName());
		vendor.setContactEmail(dto.getContactEmail());  
		
		return vendorRepository.save(vendor);
		
	}

	@Override
	public List<Vendor> getAllVendors() {
		
		return vendorRepository.findAll();
	}

	@Override
	public Vendor getVendorById(Long id) {
		
		
		return vendorRepository.findById(id)
				.orElseThrow(()-> {
					
                    return new ResourceNotFoundException("Vendor not found");
				});
	}

}

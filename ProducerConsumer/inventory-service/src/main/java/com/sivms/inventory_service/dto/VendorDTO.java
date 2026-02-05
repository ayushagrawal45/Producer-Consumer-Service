package com.sivms.inventory_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VendorDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String contactEmail;
    
    public String getName() {
    	return this.name;
    }
    
    public String getContactEmail() {
    	return this.contactEmail;
    }
}



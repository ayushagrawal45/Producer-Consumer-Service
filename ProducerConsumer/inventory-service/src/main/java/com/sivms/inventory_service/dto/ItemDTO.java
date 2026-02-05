package com.sivms.inventory_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ItemDTO {
	
	 private Long id;
	 
    public Long getId() {
		return id;
	}

	 public void setId(Long id) {
		 this.id = id;
	 }

	@NotBlank
    private String itemName;

    @Min(1)
    private int quantity;
    
    private double price;
    
    private Long vendorId;

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}
	public String getItemName() {
		return this.itemName;
	}
	public int getQuantity() {
		return this.quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
}
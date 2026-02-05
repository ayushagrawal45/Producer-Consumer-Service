package com.inventory.consumer_service.dto;

import lombok.Data;

@Data
public class ItemResponse {

    private Long id;
    private String itemName;
    private int quantity;
    private double price;
    public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	private VendorResponse vendor;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public VendorResponse getVendor() {
		return vendor;
	}
	public void setVendor(VendorResponse vendor) {
		this.vendor = vendor;
	}
}

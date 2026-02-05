package com.ismael.stockmanagement;

public class Product {
	
	private String product;
	private double price;
	private int stockQuantity;
	
	public Product(String product, double price, int stockQuantity) throws InvalidNumberException {
		if(price <= 0) {
	        throw new InvalidNumberException("Price must be greater than 0!");
	    }
	    if(stockQuantity < 0) {
	        throw new InvalidNumberException("Quantity cannot be negative!");
	    }
		
		this.product = product;
		this.price = price;
		this.stockQuantity = stockQuantity;
	}
	
	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	@Override
	public String toString() {
		return "\nProduct: " + product + ", Price: R$" + price + ", Quantity: " + stockQuantity;
	}

}

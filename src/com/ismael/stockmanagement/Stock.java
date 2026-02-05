package com.ismael.stockmanagement;

import java.util.ArrayList;

public class Stock {
	
	private ArrayList<Product> productList;
	
	public Stock(ArrayList<Product> productList) {
		this.productList = productList;
	}

	void addProduct(Product product) throws InvalidNumberException {
		productList.add(product);
		
	}
	
	void removeProduct(String productName) throws IllegalArgumentException{
		for(Product p : productList) {
			if(p.getProduct().equalsIgnoreCase(productName)) {
				productList.remove(p);
				return;
			}
		}
		
		throw new IllegalArgumentException("Product '" + productName + "' not found.");
	}
	
	void updateQuantity(String productName, int quantity) throws InvalidNumberException, IllegalArgumentException{
		
		if(quantity <= 0) {
			throw new InvalidNumberException("Enter a valid value!");
		}
		
		for(Product p : productList) {
			if(p.getProduct().equalsIgnoreCase(productName)) {
				p.setStockQuantity(quantity);
				return;
			}
		}
		throw new IllegalArgumentException("Product '" + productName + "' not found.");
	}
	
	String listProducts() {
		
		String s = "";
		for (Product p : productList) {
			s += p.toString();
		}
		
		return s;
	}
	
	String searchProduct(String productName) throws IllegalArgumentException{
		for(Product p : productList) {
			if(p.getProduct().equalsIgnoreCase(productName)) {
				return p.toString();
			}
		}
		
		throw new IllegalArgumentException("Product '" + productName + "' not found.");	
	}
	
	double calculateStockValue() {
		
		double totalSum = 0;
		
		for(Product p : productList) {
			totalSum  += (p.getPrice() * p.getStockQuantity());
		}
		
		return totalSum;
	}

}
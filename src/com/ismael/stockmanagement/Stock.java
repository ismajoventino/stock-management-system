package com.ismael.stockmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Stock {
	
	private List<Product> productList = new ArrayList<>();
	
	public Stock() {}
	
	public Stock(ArrayList<Product> productList) {
		this.productList = productList;
	}

	void addProduct(Product product) throws InvalidNumberException {
		productList.add(product);
		
	}
	
	void removeProduct(String productName) throws IllegalArgumentException{
		if(productList.removeIf(p -> p.getProduct().equalsIgnoreCase(productName))) {
			return;
		}
		
		throw new IllegalArgumentException("Product '" + productName + "' not found.");
	}
	
	void updateQuantity(String productName, int quantity) throws InvalidNumberException, IllegalArgumentException{
		if(quantity <= 0) {
			throw new InvalidNumberException("Enter a valid value!");
		}
		
		Product product = productList.stream()
			.filter(p -> p.getProduct().equalsIgnoreCase(productName))
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException("Product '" + productName + "' not found."));
			
		product.setStockQuantity(quantity);
		
	}
	
	String listProducts() {
		String s = productList.stream()
			.map(Product::toString)
			.collect(Collectors.joining());
		
		return s;
	}
	
	String searchProduct(String productName) throws IllegalArgumentException{
		String product = productList.stream()
			.filter(p -> p.getProduct().equalsIgnoreCase(productName))
			.findFirst()
			.map(Product::toString)
			.orElseThrow(() -> new IllegalArgumentException("Product '" + productName + "' not found."));
		
		return product;
	}
	
	double calculateStockValue() {
		return productList.stream()
			.mapToDouble(p -> p.getPrice() * p.getStockQuantity())
			.sum();
	}

}

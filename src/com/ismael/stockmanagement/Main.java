package com.ismael.stockmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		ArrayList<Product> productList = new ArrayList<>();
		
		Stock stock = new Stock(productList);
		
		byte option = 0;
		
		do {
			
			System.out.println("-------MENU--------");
			System.out.println("1. Add Product.");
			System.out.println("2. Remove Product.");
			System.out.println("3. Update Quantity.");
			System.out.println("4. List Products.");
			System.out.println("5. Search Product.");
			System.out.println("6. Calculate Stock Value.");
			System.out.println("0. Exit");
			option = scan.nextByte();
			scan.nextLine();
			
			switch(option) {
			case 0:
				System.out.println("Closing application.");
				System.exit(0);
			case 1: 
				try {
					System.out.println("Enter product name: ");
					String name = scan.nextLine();
					System.out.println("Enter product price:");
					double price = scan.nextDouble();
					System.out.println("Enter stock quantity:");
					int quantity = scan.nextInt();
				
					Product product = new Product(name, price, quantity);
					stock.addProduct(product);
					
					System.out.println("Product added!");
				}
				catch (InvalidNumberException e) {
					System.out.println("ERROR: " + e.getMessage());
				}
				break;
				
			case 2:
				try {
					System.out.println("Enter product name: ");
					String productName = scan.nextLine();
					
					stock.removeProduct(productName);
					
					System.out.println("Product removed successfully");
				}
				catch(IllegalArgumentException e) {
					System.out.println("ERROR: " + e.getMessage());
				}
				break;
				
			case 3: 
				try {
					System.out.println("Enter product name:");
					String name = scan.nextLine();
					
					stock.searchProduct(name);
					
					System.out.println("Enter new quantity: ");
					int newQuantity = scan.nextInt();
					
					stock.updateQuantity(name, newQuantity);
					System.out.println("Quantity changed successfully!");
				}
				catch (InvalidNumberException | IllegalArgumentException e) {
					System.out.println("ERROR: " + e.getMessage());
				}
				break;
				
			case 4:
				System.out.println(stock.listProducts());
				break;
				
			case 5:
				try {
					System.out.println("Enter product name: ");
					String name = scan.nextLine();
					System.out.println(stock.searchProduct(name));
				}
				catch(IllegalArgumentException e) {
					System.out.println("ERROR: " + e.getMessage());
				}
				break;
				
			case 6: 
				System.out.println("Total stock value: $" + stock.calculateStockValue());
				break;
			default:
				System.out.println("Invalid option!");
				break;
			}
			
		} while (option != 0);
		
		scan.close();
	}

}
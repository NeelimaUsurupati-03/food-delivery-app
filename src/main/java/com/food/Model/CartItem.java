package com.food.Model;

import java.math.BigDecimal;

public class CartItem {
	private int meniId;
	private int restaurantId;
	private String name;
	private double price;
	private int quantity;
	
	
	public CartItem()
	{
		
	}
	
	public CartItem(int meniId, int restaurantId, String name, double price, int quantity) {
		super();
		this.meniId = meniId;
		this.restaurantId = restaurantId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public int getMeniId() {
		return meniId;
	}

	public void setMeniId(int meniId) {
		this.meniId = meniId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public int getTotalPrice()
	{
		return (int) (quantity*price);
	}
}

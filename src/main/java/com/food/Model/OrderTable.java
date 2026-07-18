package com.food.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderTable {
	private int orderID;
	private int userID;
	private LocalDateTime orderDate;
	private BigDecimal totalAmount;
	private String status;
	private String paymentMethod;
	private int restaurantID;
	
	public OrderTable()
	{
		
	}

	public OrderTable(int userID, String paymentMethod, int restaurantID) {
		super();
		this.userID = userID;
		this.paymentMethod = paymentMethod;
		this.restaurantID = restaurantID;
	}

	public int getOrderID() {
		return orderID;
	}

	public void setOrderID(int orderId) {
		this.orderID = orderId;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public int getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}

	public OrderTable(int orderID, int userID, LocalDateTime orderDate, BigDecimal totalAmount, String status,
			String paymentMethod, int restaurantID) {
		super();
		this.orderID = orderID;
		this.userID = userID;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
		this.restaurantID = restaurantID;
	}

	@Override
	public String toString() {
		return "OrderTable [orderId=" + orderID + ", userID=" + userID + ", orderDate=" + orderDate + ", totalAmount="
				+ totalAmount + ", status=" + status + ", paymentMethod=" + paymentMethod + ", restaurantID="
				+ restaurantID + "]";
	}
	
}


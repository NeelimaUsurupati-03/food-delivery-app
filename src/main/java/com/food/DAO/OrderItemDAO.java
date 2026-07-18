package com.food.DAO;

import java.util.List;

import com.food.Model.OrderItem;

public interface OrderItemDAO {
	
	void addOrderItem(OrderItem orderItem);
	
	void updateOrderItem(OrderItem orderItem);
	
	void deleteOrderItem(int orderItem);
	
	OrderItem getOrderItem(int orderItemID);
	
	List<OrderItem> getAllOrderItems();
	
	

}

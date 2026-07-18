package com.food.DAO;

import java.util.List;

import com.food.Model.OrderTable;

public interface OrderTableDAO {

	int addOrder(OrderTable order);
	
	void updateOrder(OrderTable order);
	
	void deleteOrder(int orderID);
	
	OrderTable getOrder(int orderID);
	
	List<OrderTable> getOrdersByUserId(int userID);
	
	List<OrderTable> getAllOrders();
	
}

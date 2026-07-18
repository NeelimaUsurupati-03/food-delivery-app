package com.food.utility;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.food.DAO.OrderItemDAO;
import com.food.DAOImpl.MenuDAOImpl;
import com.food.DAOImpl.OrderItemDAOImpl;
import com.food.DAOImpl.OrderTableDAOImpl;
import com.food.DAOImpl.RestaurantsDAOImpl;
import com.food.DAOImpl.UserDAOImpl;
import com.food.Model.Menu;
import com.food.Model.OrderItem;
import com.food.Model.OrderTable;
import com.food.Model.Restaurant;
import com.food.Model.User;

public class Launch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			java.sql.Connection con = DBConnection.getConnection();
			System.out.println("Connection successful: " + con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		//		System.out.println("Enter the userName");
		//		String userName = sc.next();
		//		System.out.println("Enter the password");
		//		String password = sc.next();
		//		System.out.println("Enter the email");
		//		String email = sc.next();
		//		System.out.println("Enter the address");
		//		String address = sc.next();
		//		System.out.println("Enter the role");
		//		String role = sc.next();
		//		
		//		User u = new User(userName, password, email, address, role);
		//		
		//		UserDAOImpl udao = new UserDAOImpl();
		//		udao.addUser(u);
		//		User user = udao.getUser(6);
		//		System.out.println(user);

		//		User user = udao.getUser(1);

		//		user.setAddress("Mico Layout");
		//		user.setEmail("ravi@tap.com");
		//		user.setPassword("abs");
		//		udao.updateUser(user);

		//		udao.deleteUser(6);

		//		List<User> allUsers = udao.getAllUsers();
		//		for(User user:allUsers)
		//		{
		//			System.out.println(user);
		//		}
		//		

		//<------------- FOR RESTAURANT ------------>

		//		System.out.println("Enter the Restaurant Name: ");
		//		String name = sc.nextLine();
		//		System.out.println("Enter the Restaurant CuisineType: ");
		//		String cuisineType = sc.next();
		//		System.out.println("Enter the DeliveryTime: ");
		//		int deliveryTime = sc.nextInt();
		//		sc.nextLine();
		//		System.out.println("Enter the Restaurant Address: ");
		//		String address = sc.nextLine();
		//		
		//		Restaurant resta = new Restaurant(name, cuisineType, deliveryTime, address);
		//	

		RestaurantsDAOImpl restaurantDAOImpl = new RestaurantsDAOImpl();

		//
		//		restaurantDAOImpl.addRestaurant(resta);
		//		Restaurant restaurant = restaurantDAOImpl.getRestaurant(2);
		//		System.out.println(restaurant);

		//		restaurantDAOImpl.deleteRestaurant(1);

		//		List<Restaurant> allRestaurants = restaurantDAOImpl.getAllRestaurants();
		//		for(Restaurant restaurant: allRestaurants)
		//		{
		//			System.out.println(restaurant);
		//		}
		//		Restaurant restaurant = restaurantDAOImpl.getRestaurant(3);
		//		restaurant.setName("McDominonce");
		//		
		//		restaurantDAOImpl.updateRestaurant(restaurant);

		// <---------------- FOR MENU ------------------->

		//		System.out.println("Enter the RestaurantID: ");
		//		int restaurantID = sc.nextInt();
		//		sc.nextLine();
		//		System.out.println("Enter the itemName: ");
		//		String itemName = sc.nextLine();
		//		System.out.println("Enter Description: ");
		//		String descrption = sc.nextLine();
		//		System.out.println("Enter the Price");
		//		BigDecimal price = sc.nextBigDecimal();

		//		Menu menu = new Menu(restaurantID, descrption, descrption, price);
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();

		//		menuDAOImpl.addMenu(menu);
		//		menuDAOImpl.deleteMenu(3);
		//		Menu menu = menuDAOImpl.getMenu(2);
		//		System.out.println(menu);

		//		List<Menu> allMenu = menuDAOImpl.getAllMenu();
		//		for(Menu menu : allMenu)
		//		{
		//			System.out.println(menu);
		//		}

		//		System.out.println("Enter the MenuID you want to Change: ");
		//
		//		int menuID = sc.nextInt();
		//
		//		Menu menu = menuDAOImpl.getMenu(menuID);
		//
		//		menu.setItemName("Roti");
		//
		//		menuDAOImpl.updateMenu(menu);
		//
		//		System.out.println("Updated Successfully");

		//<------------------- ORDER TABLE ------------------->

		//		System.out.println("Enter the UserID: ");
		//		int userID = sc.nextInt();
		//		sc.nextLine();
		//		System.out.println("Enter the Payment Method");
		//		String paymentMethod = sc.nextLine();
		//		System.out.println("Enter RestaurantID: ");

		//		int restaurantID = sc.nextInt();

		OrderTableDAOImpl oti = new OrderTableDAOImpl();

		//		OrderTable orderTable = new OrderTable(userID, paymentMethod, restaurantID);
		//		oti.addOrder(orderTable);
		//		oti.deleteOrder(5);
		//		System.out.println(oti.getOrder(1));

		//		List<OrderTable> orders = oti.getAllOrders();
		//		for(OrderTable o : orders) {
		//		    System.out.println(o);  // each on new line ✅
		//		}

		//		System.out.println("Enter the orderID where you want to Update: ");
		//		int orderID = sc.nextInt();
		//		
		//		OrderTable order = oti.getOrder(orderID);
		//		
		//		order.setStatus("CONFIRMED");
		//		
		//		oti.updateOrder(order);
		//		
		//<------------- ORDER ITEM-------------->

		//		System.out.println("Enter the OrderID: ");
		//		int orderID = sc.nextInt();
		//		System.out.println("Enter the Quantity: ");
		//		int quantity = sc.nextInt();
		//		System.out.println("Enter the MenuID: ");
		//		int menuID = sc.nextInt();
		//		
		//		OrderItem orderItemDAO = new OrderItem(orderID,quantity,menuID);
		//		
		OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();
		//	orderItemDAOImpl.addOrderItem(orderItemDAO);
		//		orderItemDAOImpl.deleteOrderItem(3);
		//	System.out.println(orderItemDAOImpl.getOrderItem(1));

		//		List<OrderItem> items = orderItemDAOImpl.getAllOrderItems();
		//		for(OrderItem o :items)
		//		{
		//			System.out.println(o);
		//		}

		//		System.out.println("Enter the OrderItemID you want to update: ");
		//		int orderItemID = sc.nextInt();
		//		
		//		OrderItem orderItem = orderItemDAOImpl.getOrderItem(orderItemID);
		//		orderItem.setQuantity(5);
		//		orderItemDAOImpl.updateOrderItem(orderItem);



	}

}

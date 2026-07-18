package com.food.DAOImpl;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.OrderTableDAO;
import com.food.Model.OrderTable;
import com.food.utility.DBConnection;

public class OrderTableDAOImpl implements OrderTableDAO {

	private static final String INSERT_QUERY =
			"insert into ordertable(userID, orderDate, totalAmount, status, paymentMethod, restaurantID) "
					+ "Values(?,?,?,?,?,?)";

	private static final String DELETE_QUERY = "Delete from ordertable where orderID = ?";

	private static final String SELECT_QUERY = "Select * from ordertable where orderID = ?";

	private static final String SELECT_ALL_QUERY = "Select * from ordertable";

	private static final String UPDATE_QUERY = "UPDATE ordertable SET "
			+ "userID=?, orderDate=?, totalAmount=?, "
			+ "status=?, paymentMethod=?, restaurantID=? "
			+ "WHERE orderID=?";

	@Override
	public int addOrder(OrderTable order) {
		int orderId = 0;

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS);

			stmt.setInt(1, order.getUserID());

			LocalDateTime orderDate = order.getOrderDate() != null ? order.getOrderDate() : LocalDateTime.now();
			stmt.setTimestamp(2, Timestamp.valueOf(orderDate));

			BigDecimal totalAmount = order.getTotalAmount() != null ? order.getTotalAmount() : BigDecimal.ZERO;
			stmt.setBigDecimal(3, totalAmount);

			String status = order.getStatus() != null ? order.getStatus() : "Pending";
			stmt.setString(4, status);

			stmt.setString(5, order.getPaymentMethod());
			stmt.setInt(6, order.getRestaurantID());

			int i = stmt.executeUpdate();
			ResultSet res = stmt.getGeneratedKeys();
			if (res.next()) {
				orderId = res.getInt(1);
			}
			System.out.println(i + " Orders Are Added Successfully !");

		} catch (SQLException e) {
			System.out.println("ERROR while adding order: " + e.getMessage());
			e.printStackTrace();
		}
		return orderId;
	}

	@Override
	public void updateOrder(OrderTable order) {

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);

			stmt.setInt(1, order.getUserID());
			stmt.setTimestamp(2, Timestamp.valueOf(order.getOrderDate()));
			stmt.setBigDecimal(3, order.getTotalAmount());
			stmt.setString(4, order.getStatus());
			stmt.setString(5, order.getPaymentMethod());
			stmt.setInt(6, order.getRestaurantID());
			stmt.setInt(7, order.getOrderID());

			int i = stmt.executeUpdate();
			System.out.println(i + " Orders Updated Successfully! ");

		} catch (SQLException e) {
			System.out.println("ERROR while updating order: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrder(int orderID) {

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			stmt.setInt(1, orderID);
			int i = stmt.executeUpdate();
			System.out.println(i + " Order Deleted Successfully ");

		} catch (SQLException e) {
			System.out.println("ERROR while deleting order: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public OrderTable getOrder(int orderID) {

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
			stmt.setInt(1, orderID);

			ResultSet res = stmt.executeQuery();
			while (res.next()) {
				int id = res.getInt("orderID");
				int userID = res.getInt("userID");
				LocalDateTime orderDate = res.getTimestamp("orderDate").toLocalDateTime();
				BigDecimal totalAmount = res.getBigDecimal("totalAmount");
				String status = res.getString("status");
				String paymentMethod = res.getString("paymentMethod");
				int restaurantID = res.getInt("restaurantID");

				return new OrderTable(id, userID, orderDate, totalAmount, status, paymentMethod, restaurantID);
			}

		} catch (SQLException e) {
			System.out.println("ERROR while fetching order: " + e.getMessage());
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<OrderTable> getAllOrders() {

		Connection con = DBConnection.getConnection();
		ArrayList<OrderTable> list = new ArrayList<OrderTable>();

		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY);
			while (res.next()) {
				int orderID = res.getInt("orderID");
				int userID = res.getInt("userID");
				LocalDateTime orderDate = res.getTimestamp("orderDate").toLocalDateTime();
				BigDecimal totalAmount = res.getBigDecimal("totalAmount");
				String status = res.getString("status");
				String paymentMethod = res.getString("paymentMethod");
				int restaurantID = res.getInt("restaurantID");

				list.add(new OrderTable(orderID, userID, orderDate, totalAmount, status, paymentMethod, restaurantID));
			}
			return list;

		} catch (SQLException e) {
			System.out.println("ERROR while fetching all orders: " + e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
	// Add this new method
	@Override 
	public List<OrderTable> getOrdersByUserId(int userID) {
		List<OrderTable> list = new ArrayList<>();
		String query = "SELECT * FROM ordertable WHERE userID = ? ORDER BY orderDate DESC";

		try(Connection con = DBConnection.getConnection();
				PreparedStatement stmt = con.prepareStatement(query)){

			stmt.setInt(1, userID);
			ResultSet res = stmt.executeQuery();

			while (res.next()) {
				list.add(new OrderTable(
						res.getInt("orderID"),
						res.getInt("userID"),
						res.getTimestamp("orderDate").toLocalDateTime(),
						res.getBigDecimal("totalAmount"),
						res.getString("status"),
						res.getString("paymentMethod"),
						res.getInt("restaurantID")
						));
			}
		} catch (SQLException e) { 
			e.printStackTrace(); 
		}
		return list;
	}
}


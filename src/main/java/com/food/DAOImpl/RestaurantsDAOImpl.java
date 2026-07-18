package com.food.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.RestaurantDAO;
import com.food.Model.Restaurant;
import com.food.utility.DBConnection;

public class RestaurantsDAOImpl implements RestaurantDAO{

	private static final String INSERT_QUERY ="Insert into restaurant "
			+ " (restaurantName, cuisineType, deliveryTime, address, rating, contact, email, isActive)"
			+ " Values(?,?,?,?,?,?,?,?)";
	
	private static final String UPDATE_QUERY ="update Restaurant Set "
			+ " restaurantName = ?, cuisineType=?, deliveryTime=?, address=?, rating=?, isActive=?, imagePath=?, contact=?, email=?"
			+ " where restaurantID = ?";
	
	private static final String SELECT_QUERY = "Select * from restaurant where restaurantID = ?";
	private static final String DELETE_QUERY = "Delete from restaurant where restaurantID =?";
	private static final String SELECT_ALL_QUERY ="Select * from restaurant";
	private static final String SEARCH_QUERY = "Select * from restaurant where restaurantName LIKE ? OR cuisineType LIKE ?";

	@Override
	public void addRestaurant(Restaurant restaurant) {
		try(Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY)){

			stmt.setString(1, restaurant.getName());
			stmt.setString(2, restaurant.getCuisineType());
			stmt.setInt(3, restaurant.getDeliveryTime());
			stmt.setString(4, restaurant.getAddress());
			stmt.setBigDecimal(5, restaurant.getRating());
			stmt.setString(6, restaurant.getContact());
			stmt.setString(7, restaurant.getEmail());
			stmt.setBoolean(8, restaurant.isActive());

			stmt.executeUpdate();

		} catch (SQLException e) { e.printStackTrace(); }
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		try(Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY)){
			
			stmt.setString(1,restaurant.getName());
			stmt.setString(2, restaurant.getCuisineType());
			stmt.setInt(3, restaurant.getDeliveryTime());
			stmt.setString(4, restaurant.getAddress());
			stmt.setBigDecimal(5, restaurant.getRating());
			stmt.setBoolean(6, restaurant.isActive());
			stmt.setString(7,restaurant.getImagePath());
			stmt.setString(8,restaurant.getContact());
			stmt.setString(9,restaurant.getEmail());
			stmt.setInt(10, restaurant.getRestaurantID());

			stmt.executeUpdate();
	} catch (SQLException e) { e.printStackTrace(); }
	}

	@Override
	public Restaurant getRestaurant(int restaurantID) {
		try(Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY)){
			
			stmt.setInt(1, restaurantID);
			ResultSet res = stmt.executeQuery();

			if(res.next())
			{
				return new Restaurant(
					res.getInt("restaurantID"),
					res.getString("restaurantName"),
					res.getString("cuisineType"),
					res.getInt("deliveryTime"),
					res.getString("address"),
					res.getBigDecimal("rating"),
					res.getBoolean("isActive"),
					res.getString("imagePath"),
					res.getString("contact"),
					res.getString("email")
				);
			}
		} catch (SQLException e) { e.printStackTrace(); }
		return null;
	}

	@Override
	public void deleteRestaurant(int restaurantID) {
		try(Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY)){
			stmt.setInt(1, restaurantID);
			stmt.executeUpdate();
	} catch (SQLException e) { e.printStackTrace(); }
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		ArrayList<Restaurant> list = new ArrayList<Restaurant>();
		try(Connection con = DBConnection.getConnection();
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY)){

			while(res.next())
			{
				list.add(new Restaurant(
					res.getInt("restaurantID"),
					res.getString("restaurantName"),
					res.getString("cuisineType"),
					res.getInt("deliveryTime"),
					res.getString("address"),
					res.getBigDecimal("rating"),
					res.getBoolean("isActive"),
					res.getString("imagePath"),
					res.getString("contact"),
					res.getString("email")
				));
			}
	} catch (SQLException e) { e.printStackTrace(); }
		return list;
	}

	@Override
	public List<Restaurant> searchRestaurants(String keyword) { 
		ArrayList<Restaurant> list = new ArrayList<Restaurant>();
		try(Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con.prepareStatement(SEARCH_QUERY)){
			
			stmt.setString(1, "%" + keyword + "%");
			stmt.setString(2, "%" + keyword + "%");
			ResultSet res = stmt.executeQuery();
			
			while(res.next()) {
				list.add(new Restaurant(
					res.getInt("restaurantID"),
					res.getString("restaurantName"),
					res.getString("cuisineType"),
					res.getInt("deliveryTime"),
					res.getString("address"),
					res.getBigDecimal("rating"),
					res.getBoolean("isActive"),
					res.getString("imagePath"),
					res.getString("contact"),
					res.getString("email")
				));
			}
	} catch (SQLException e) { e.printStackTrace(); }
		return list;
	} // <-- IDI ADD CHESANU
} // <-- CLASS CLOSE
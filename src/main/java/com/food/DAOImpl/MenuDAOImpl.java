package com.food.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.MenuDAO;
import com.food.Model.Menu;
import com.food.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {
	
	private static final String INSERT_QUERY ="Insert into menu(restaurantID,itemName,description,price)"
			+ " Values(?,?,?,?)";
	private static final String DELETE_QUERY="Delete from menu where menuID = ?";
	private static final String SELECT_QUERY ="Select * from menu where menuID=?";
	private static final String SELECT_ALL_QUERY = "select* from menu";
	private static final String UPDATE_QUERY = "UPDATE menu"
			+ " SET itemName=?, description=?, price=?, imagePath=?, isAvailable=? "
			+ " WHERE menuId=?";
	private static final String SELECT_QUERY_RESTAURANT ="Select * from menu where restaurantID=?";
	private static final String SEARCH_QUERY = "Select * from menu where itemName LIKE ? OR description LIKE ?";

	@Override
	public void addMenu(Menu menu) {
		Connection con = DBConnection.getConnection();
		try {
			
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			stmt.setInt(1, menu.getRestaurantID());
			stmt.setString(2, menu.getItemName());
			stmt.setString(3,menu.getDescription());
			stmt.setDouble(4, menu.getPrice());
			
			int i = stmt.executeUpdate();
			System.out.println(i+"Menu are Inserted");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateMenu(Menu menu) {
		Connection con = DBConnection.getConnection();
		try {
			
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			
			pstmt.setString(1, menu.getItemName());
			pstmt.setString(2, menu.getDescription());
	        pstmt.setDouble(3, menu.getPrice());
	        pstmt.setString(4, menu.getImagePath());
	        pstmt.setBoolean(5, menu.isAvailable());
	        pstmt.setInt(6, menu.getMenuID());
			
			int i = pstmt.executeUpdate();
					
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int menuID) {
		
		Connection con = DBConnection.getConnection();
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			stmt.setInt(1, menuID);
			int i = stmt.executeUpdate();
			System.out.println(i+"Menu Deleted Successfully!");
					
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Menu getMenu(int menuID) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
			stmt.setInt(1,menuID);
			ResultSet res = stmt.executeQuery();
			
			while(res.next())
			{
				int id = res.getInt("menuID");
				int restuarantID= res.getInt("restaurantID");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				double price = res.getDouble("price");
				boolean isAvailable = res.getBoolean("isAvailable");
				String imagePath = res.getString("imagePath");
				
				Menu menu = new Menu(id,restuarantID,itemName,description,price,isAvailable,imagePath);
				
				
				return menu;
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Menu> getAllMenu() {

		Connection con = DBConnection.getConnection();
		
		ArrayList<Menu> list = new ArrayList<Menu>();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY);
			while(res.next())
			{
				int menuID = res.getInt("menuID");
				int restaurantID = res.getInt("restaurantID");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				double price = res.getDouble("price");
				boolean isAvailable = res.getBoolean("isAvailable");
				String imagePath = res.getString("imagePath");
				
				Menu menu = new Menu(menuID,restaurantID,itemName,description,price,isAvailable,imagePath);
				list.add(menu);
			}
					
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public List<Menu> getMenuByRestaurantID(int restaurantID) {
		Connection con = DBConnection.getConnection();
	    ArrayList<Menu> list1 = new ArrayList<Menu>();
	    try {
	        PreparedStatement stmt = con.prepareStatement(SELECT_QUERY_RESTAURANT);
	        stmt.setInt(1, restaurantID);
	        ResultSet res = stmt.executeQuery();
	        while (res.next()) {
	            int menuID = res.getInt("menuID");
	            int id = res.getInt("restaurantID");
	            String itemName = res.getString("itemName");
	            String description = res.getString("description");
	            double price = res.getDouble("price");
	            boolean isAvailable = res.getBoolean("isAvailable");
	            String imagePath = res.getString("imagePath");

	            Menu menu = new Menu(menuID, id, itemName, description, price, isAvailable, imagePath);
	            list1.add(menu);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return list1;
	}

	// NEW METHOD: search menu items by name or description
	public List<Menu> searchMenu(String keyword) {
		Connection con = DBConnection.getConnection();
		ArrayList<Menu> list = new ArrayList<Menu>();
		try {
			PreparedStatement stmt = con.prepareStatement(SEARCH_QUERY);
			String likeKeyword = "%" + keyword + "%";
			stmt.setString(1, likeKeyword);
			stmt.setString(2, likeKeyword);

			ResultSet res = stmt.executeQuery();
			while(res.next())
			{
				int menuID = res.getInt("menuID");
				int restaurantID = res.getInt("restaurantID");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				double price = res.getDouble("price");
				boolean isAvailable = res.getBoolean("isAvailable");
				String imagePath = res.getString("imagePath");

				Menu menu = new Menu(menuID, restaurantID, itemName, description, price, isAvailable, imagePath);
				list.add(menu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
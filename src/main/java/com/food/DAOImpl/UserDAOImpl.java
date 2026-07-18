package com.food.DAOImpl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.UserDAO;
import com.food.Model.User;
import com.food.utility.DBConnection;

public class UserDAOImpl implements UserDAO{

	private static final String INSERT_QUERY ="Insert into user "
			+ " (userName, password,email,address,role)"
			+ " Values(?,?,?,?,?)";
	private static final String UPDATE_QUERY ="update User Set "
			+ " userName = ?, password=?,email=?,address=?,role=?"
			+ " where userID = ?";
	private static final String SELECT_QUERY = "Select * from user where userID = ?";
	private static final String DELETE_QUERY = "Delete from user where userID =?";
	private static final String SELECT_ALL_QUERY ="Select * from user";
	

	@Override
	public int addUser(User user) {

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);

			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());

			int i = stmt.executeUpdate();
		//	System.out.println(i+"User added successfully!");
			return i;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;

	}

	@Override
	public void updateUser(User user) {

		Connection con = DBConnection.getConnection();
		
		try {
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			stmt.setString(1,user.getUserName());
			stmt.setString(2, user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());
			stmt.setInt(6, user.getUserID());
			
			int i = stmt.executeUpdate();
			System.out.println(i+"User Updated");
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public User getUser(int userId) {

		Connection con = DBConnection.getConnection();


		try {
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
			stmt.setInt(1, userId);
			ResultSet res = stmt.executeQuery();

			while(res.next())
			{
				int userID = res.getInt("userID");
				String userName = res.getString("userName");
				String password = res.getString("password");
				String email = res.getString("email");
				String address = res.getString("address");
				String role = res.getString("role");
				Date createdDate = res.getDate("createdDate");
				Date lastLoginDate = res.getDate("lastLoginDate");
				
				User user = new User(userID, userName, password, email, address,role,createdDate,lastLoginDate);
				return user;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;

	}

	@Override
	public void deleteUser(int userId) {
		
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			stmt.setInt(1, userId);
			int i = stmt.executeUpdate();
			System.out.println(i+"User Deleted");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public User getUserByUseremail(String email)
	{
		User user=null;
		String sql = "Select * from user WHERE email=?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql))
		{
			stmt.setString(1, email);
			ResultSet res = stmt.executeQuery();
			while(res.next())
			{
				user = new User();
				user.setUserID(res.getInt("UserID"));
				user.setUserName(res.getString("Username"));
				user.setPassword(res.getString("Password"));
				user.setEmail(res.getString("Email"));
				user.setAddress(res.getString("Address"));
				user.setRole(res.getString("Role"));
			}
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return user;
		
	}
	@Override
	public List<User> getAllUsers() {
		
		ArrayList<User> list = new ArrayList<User>();
		Connection con = DBConnection.getConnection();
		try {
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY);
			
			while(res.next())
			{
				int userID = res.getInt("userID");
				String userName = res.getString("userName");
				String password = res.getString("password");
				String email = res.getString("email");
				String address = res.getString("address");
				String role = res.getString("role");
				Date createdDate = res.getDate("createdDate");
				Date lastLoginDate = res.getDate("lastLoginDate");
				
				User user = new User(userID, userName, password, email, address,role,createdDate,lastLoginDate);
				list.add(user);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
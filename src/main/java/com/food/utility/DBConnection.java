package com.food.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/food_delivery_application";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "your_real_password123";
    private static Connection con = null;

    public static Connection getConnection()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);    
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            throw new RuntimeException("DB Connection failed: " + e.getMessage(), e);
        }
        catch (ClassNotFoundException e)
        {
            e.printStackTrace();
            throw new RuntimeException("JDBC Driver not found: " + e.getMessage(), e);
        }
        return con;
    }
}
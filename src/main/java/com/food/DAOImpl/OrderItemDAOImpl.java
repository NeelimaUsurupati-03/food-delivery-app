package com.food.DAOImpl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.OrderItemDAO;
import com.food.Model.OrderItem;
import com.food.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private static final String INSERT_QUERY = "Insert into orderitem(orderID,quantity,itemTotal,menuID)"
            + " Values(?,?,?,?)";

    private static final String DELETE_QUERY = "Delete from orderitem where orderItemID = ? ";
    private static final String SELECT_QUERY = "Select * from orderitem where orderItemID=? ";
    private static final String SELECT_ALL_QUERY = "Select * from orderitem";

    private static final String UPDATE_QUERY = "Update orderitem set "
            + " orderID = ?, quantity =?, itemTotal = ?, menuID = ?"
            + " where orderItemID = ?";

    @Override
    public void addOrderItem(OrderItem orderItem) {
        Connection con = DBConnection.getConnection();
        try {
            PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
            stmt.setInt(1, orderItem.getOrderID());
            stmt.setInt(2, orderItem.getQuantity());
            stmt.setBigDecimal(3, orderItem.getItemTotal());
            stmt.setInt(4, orderItem.getMenuID());

            int i = stmt.executeUpdate();
            System.out.println(i + " OrderItems are Inserted Successfully! ");
        } catch (SQLException e) {
            System.out.println("ERROR while inserting order item: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {
        Connection con = DBConnection.getConnection();
        try {
            PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
            stmt.setInt(1, orderItem.getOrderID());
            stmt.setInt(2, orderItem.getQuantity());
            stmt.setBigDecimal(3, orderItem.getItemTotal());
            stmt.setInt(4, orderItem.getMenuID());
            stmt.setInt(5, orderItem.getOrderItemID());

            int i = stmt.executeUpdate();
            System.out.println(i + " Items updated successfully! ");
        } catch (SQLException e) {
            System.out.println("ERROR while updating order item: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemID) {
        Connection con = DBConnection.getConnection();
        try {
            PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
            stmt.setInt(1, orderItemID);
            int i = stmt.executeUpdate();
            System.out.println(i + " OrderItems Removed Successfully! ");
        } catch (SQLException e) {
            System.out.println("ERROR while deleting order item: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemID) {
        Connection con = DBConnection.getConnection();
        try {
            PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
            stmt.setInt(1, orderItemID);
            ResultSet res = stmt.executeQuery();
            while (res.next()) {
                int ID = res.getInt("orderItemID");
                int orderID = res.getInt("orderID");
                int quantity = res.getInt("quantity");
                BigDecimal itemTotal = res.getBigDecimal("itemTotal");
                int menuID = res.getInt("menuID");
                return new OrderItem(orderID, ID, quantity, itemTotal, menuID);
            }
        } catch (SQLException e) {
            System.out.println("ERROR while fetching order item: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        Connection con = DBConnection.getConnection();
        ArrayList<OrderItem> list = new ArrayList<OrderItem>();
        try {
            Statement stmt = con.createStatement();
            ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY);
            while (res.next()) {
                int orderItemID = res.getInt("orderItemID");
                int orderID = res.getInt("orderID");
                int quantity = res.getInt("quantity");
                BigDecimal itemTotal = res.getBigDecimal("itemTotal");
                int menuID = res.getInt("menuID");
                list.add(new OrderItem(orderID, orderItemID, quantity, itemTotal, menuID));
            }
            return list;
        } catch (SQLException e) {
            System.out.println("ERROR while fetching all order items: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
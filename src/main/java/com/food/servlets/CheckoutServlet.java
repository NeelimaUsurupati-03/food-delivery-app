package com.food.servlets;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.food.DAOImpl.OrderItemDAOImpl;
import com.food.DAOImpl.OrderTableDAOImpl;
import com.food.Model.Cart;
import com.food.Model.CartItem;
import com.food.Model.OrderItem;
import com.food.Model.OrderTable;
import com.food.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null) {
            RequestDispatcher rd = req.getRequestDispatcher("Login.html");
            rd.forward(req, resp);
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("Cart.jsp");
            return;
        }

        int restaurantId = (Integer) session.getAttribute("restaurantId");
        double finalAmount = ((Number) session.getAttribute("finalAmount")).doubleValue();
        String paymentMode = req.getParameter("paymentMode");

        OrderTable order = new OrderTable();

        order.setUserID(user.getUserID());
        order.setRestaurantID(restaurantId);
        order.setOrderDate(LocalDateTime.now());
        order.setPaymentMethod(paymentMode);
        order.setStatus("Pending");
        order.setTotalAmount(BigDecimal.valueOf(finalAmount));

        OrderTableDAOImpl orderTableDAOImpl = new OrderTableDAOImpl();
        int orderId = orderTableDAOImpl.addOrder(order);
        
        order.setOrderID(orderId);
        session.setAttribute("order", order);

        OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderID(orderId);
            orderItem.setMenuID(item.getMeniId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setItemTotal(BigDecimal.valueOf(item.getTotalPrice()));

            orderItemDAOImpl.addOrderItem(orderItem);
        }

        session.removeAttribute("cart");
        session.removeAttribute("restaurantId");
        session.removeAttribute("finalAmount");

        resp.sendRedirect("OrderConfirmation.jsp");
    }
}
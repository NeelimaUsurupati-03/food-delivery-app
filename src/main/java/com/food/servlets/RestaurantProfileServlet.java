package com.food.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.food.Model.User;

@WebServlet("/RestaurantProfileServlet")
public class RestaurantProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user"); // Login appudu session lo set chesam kada
        
        if(user == null) {
            // Login lekapothe login page ki pampu
            response.sendRedirect("Login.html");
            return;
        }
        
        // User object ni JSP ki pampu
        request.setAttribute("user", user);
        request.getRequestDispatcher("RestaurantProfile.jsp").forward(request, response);
    }
}
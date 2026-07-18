package com.food.servlets;

import java.io.IOException;
import java.util.List;

import com.food.DAOImpl.MenuDAOImpl;
import com.food.DAOImpl.RestaurantsDAOImpl;
import com.food.Model.Menu;
import com.food.Model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		RestaurantsDAOImpl restaurantDAOImpl = new RestaurantsDAOImpl();

		int restaurantID = Integer.parseInt(req.getParameter("restaurantID"));

		List<Menu> allMenuByRestaurantID = menuDAOImpl.getMenuByRestaurantID(restaurantID);
		Restaurant restaurant = restaurantDAOImpl.getRestaurant(restaurantID);

		req.setAttribute("allMenuByRestaurantID", allMenuByRestaurantID);
		req.setAttribute("restaurant", restaurant);

		RequestDispatcher rd = req.getRequestDispatcher("Menu.jsp");
		rd.forward(req, resp);
	}
}
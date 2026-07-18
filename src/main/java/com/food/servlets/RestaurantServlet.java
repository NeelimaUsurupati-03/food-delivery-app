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

@WebServlet("/callRestaurantServlet")
public class RestaurantServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		RestaurantsDAOImpl restaurantsDAOImpl = new RestaurantsDAOImpl();
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();

		String searchQuery = req.getParameter("searchQuery");

		List<Restaurant> allRestaurants;
		List<Menu> matchingMenuItems = null;

		if (searchQuery != null && !searchQuery.trim().isEmpty()) {
			// Search mode: filter restaurants + menu items by keyword
			allRestaurants = restaurantsDAOImpl.searchRestaurants(searchQuery.trim());
			matchingMenuItems = menuDAOImpl.searchMenu(searchQuery.trim());
			req.setAttribute("searchQuery", searchQuery.trim());
		} else {
			// Default mode: show all restaurants
			allRestaurants = restaurantsDAOImpl.getAllRestaurants();
		}

		req.setAttribute("allRestaurants", allRestaurants);
		req.setAttribute("matchingMenuItems", matchingMenuItems);

		RequestDispatcher rd = req.getRequestDispatcher("Restaurant.jsp");
		rd.forward(req, resp);
	}
}
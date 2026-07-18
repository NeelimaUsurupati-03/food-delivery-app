package com.food.servlets;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.food.DAOImpl.OrderTableDAOImpl;
import com.food.Model.OrderTable;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// 1. Session unda leda check
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("Login.html");
			return;
	}

	// 2. userId ni Integer ga teeskovadam - IKKADA FIX
		Integer userId = (Integer) session.getAttribute("userId");
		if(userId == null){
			response.sendRedirect("Login.html");
			return;
	}

	// 3. DEBUG - Console lo value chudataniki
		System.out.println("====== DEBUG ======");
		System.out.println("Session userId = " + userId);
		
	// 4. DB nunchi orders theeyadam
		OrderTableDAOImpl dao = new OrderTableDAOImpl();
		List<OrderTable> orderList = dao.getOrdersByUserId(userId);

		System.out.println("Orders found = " + orderList.size());
		System.out.println("===================");

	// 5. JSP ki pampadam
		request.setAttribute("orderList", orderList);
		request.getRequestDispatcher("OrderHistory.jsp").forward(request, response);
	}
}
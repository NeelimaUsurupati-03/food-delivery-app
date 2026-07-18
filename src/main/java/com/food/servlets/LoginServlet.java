package com.food.servlets;

import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;
import com.food.DAOImpl.UserDAOImpl;
import com.food.Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        UserDAOImpl userDAOImpl = new UserDAOImpl();
        User user = userDAOImpl.getUserByUseremail(email);

        // Check if user exists
        if (user == null) {
            resp.sendRedirect("Login.html");
            return;
        }

        String dbPassword = user.getPassword();

        if (BCrypt.checkpw(password, dbPassword)) {

            // Store user object in session
            session.setAttribute("user", user);
            session.setAttribute("email", email);
            session.setAttribute("userId", user.getUserID()); // ID kuda pettu, OrderHistory ki kavali

            // IDI KOTHA LOGIC
            String redirectPage = (String) session.getAttribute("redirectAfterLogin");
            if(redirectPage != null){
                session.removeAttribute("redirectAfterLogin"); // use chesaka delete chey
                resp.sendRedirect(redirectPage);
            } else {
                resp.sendRedirect("callRestaurantServlet"); // normal login ayithe ikkadiki
            }

        } else {
            resp.sendRedirect("Login.html?error=1");
        }
    }
}
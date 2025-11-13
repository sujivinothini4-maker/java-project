package com.example.servlet;

import com.example.dao.UserDAO;
import com.example.model.User;
import com.example.util.HashUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String roll = req.getParameter("roll");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String hashed = HashUtil.sha256(password);

        User user = new User(name, roll, email, hashed);
        try {
            boolean saved = userDAO.save(user);
            if (saved) {
                // After registration, redirect to login
                resp.sendRedirect(req.getContextPath() + "/login.html?reg=success");
            } else {
                req.setAttribute("error", "Registration failed.");
                req.getRequestDispatcher("/register.html").forward(req, resp);
            }
        } catch (Exception e) {
            // handle duplicate email/roll or SQL errors
            req.setAttribute("error", "Error: " + e.getMessage());
            req.getRequestDispatcher("/register.html").forward(req, resp);
        }
    }

    // Optionally handle GET to show register page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/register.html");
    }
}

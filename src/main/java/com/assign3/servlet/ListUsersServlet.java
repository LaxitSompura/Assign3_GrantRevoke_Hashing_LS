package com.assign3.servlet;

import com.assign3.dao.UserDAO;
import com.assign3.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

/**
 * Handles SELECT operation.
 * Requirement: "Create one method for selecting data from DB."
 */
@WebServlet("/list")
public class ListUsersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1) DAO select (PreparedStatement)
            List<User> users = dao.getAllUsers();

            // 2) Send list to JSP to display
            request.setAttribute("users", users);
            request.getRequestDispatcher("list.jsp").forward(request, response);

        } catch (Exception e) {
            // If DB user doesn't have SELECT, this will fail (useful for revoke demo)
            request.setAttribute("users", null);
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("list.jsp").forward(request, response);
        }
    }
}

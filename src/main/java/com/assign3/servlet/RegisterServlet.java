package com.assign3.servlet;

import com.assign3.dao.UserDAO;
import com.assign3.model.User;
import com.assign3.util.HashUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

/**
 * Handles POST from register.jsp
 * Requirement:
 * - On click Submit, store values in DB
 * - Password must be hashed (SHA-256/SHA-512) before storing
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // DAO instance to perform DB operations
    private UserDAO dao = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1) Read inputs from JSP form
            String username = request.getParameter("username");
            String password = request.getParameter("password"); // RAW password (never store raw)
            String mobile = request.getParameter("mobile");
            String email = request.getParameter("email");

            // 2) Hash the password (SHA-256)
            // In demo: emphasize password is hashed BEFORE DAO insert
            String hashed = HashUtil.sha256(password);

            // 3) Prepare model object
            User u = new User();
            u.setUsername(username);
            u.setPasswordHash(hashed);
            u.setMobile(mobile);
            u.setEmail(email);

            // 4) Insert into DB (PreparedStatement inside DAO)
            boolean ok = dao.insertUser(u);

            // 5) Send results to result.jsp (also shows hash as requirement)
            request.setAttribute("status", ok ? "Inserted Successfully" : "Insert Failed");
            request.setAttribute("hash", hashed);
            request.getRequestDispatcher("result.jsp").forward(request, response);

        } catch (Exception e) {
            // If DB user doesn't have INSERT, this will fail (useful for revoke demo)
            request.setAttribute("status", "ERROR: " + e.getMessage());
            request.setAttribute("hash", "N/A");
            request.getRequestDispatcher("result.jsp").forward(request, response);
        }
    }
}

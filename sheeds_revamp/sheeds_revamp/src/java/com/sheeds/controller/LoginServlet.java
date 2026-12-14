package com.sheeds.controller;

import com.sheeds.dao.UserDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // If someone tries to access the servlet directly via URL, just send them to the login page
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            // Authenticate and get the role back from the database
            String role = userDAO.authenticateUser(username, password);

            if (role != null) {
                // Login Successful! Create the session
                HttpSession session = request.getSession();
                session.setAttribute("user", username);
                session.setAttribute("role", role); 

                // --- ROLE-BASED ROUTING ---
                if ("admin".equals(role)) {
                    response.sendRedirect(request.getContextPath() + "/MenuServlet?view=admin");
                } else {
                    response.sendRedirect(request.getContextPath() + "/index.jsp");
                }

            } else {
                // Login Failed - Send the error parameter in the URL
                response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid_credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
            // If the database crashes, send a specific error to the URL
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=db_error");
        }
    }
}
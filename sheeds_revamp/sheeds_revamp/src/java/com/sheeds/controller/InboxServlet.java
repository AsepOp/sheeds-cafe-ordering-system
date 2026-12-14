package com.sheeds.controller;

import com.sheeds.dao.*; 
import com.sheeds.model.*; 
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InboxServlet")
public class InboxServlet extends HttpServlet {
    
    private MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        // --- 1. HANDLE DELETE ACTION ---
        if ("delete".equals(action)) {
            String id = request.getParameter("id");
            
            if (id != null && !id.trim().isEmpty()) {
                messageDAO.deleteMessage(id); // Actually triggers the database delete!
            }
            
            // Redirect straight back to the Inbox Dashboard to refresh the list
            response.sendRedirect(request.getContextPath() + "/InboxServlet?view=admin");
            return; // Stop the rest of the code from running
        }
        
        // --- 2. LOAD INBOX PAGE ---
        request.setAttribute("messages", messageDAO.getAllMessages());
        request.getRequestDispatcher("admin_inbox.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        messageDAO.addMessage(new Message("MSG-" + System.currentTimeMillis() % 1000, 
                             request.getParameter("name"), request.getParameter("email"), request.getParameter("message")));
        response.sendRedirect(request.getContextPath() + "/contact.jsp?success=true");
    }
}
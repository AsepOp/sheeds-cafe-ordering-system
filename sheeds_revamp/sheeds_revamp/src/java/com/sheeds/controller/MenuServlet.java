package com.sheeds.controller;

import com.sheeds.dao.MenuDAO;
import com.sheeds.model.MenuItem;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {
    
    private MenuDAO menuDAO = new MenuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        // --- 1. HANDLE ACTION BUTTONS (Delete via GET request) ---
        if ("delete".equals(action)) {
            String id = request.getParameter("id"); // Grab the ID from the URL
            
            if (id != null && !id.trim().isEmpty()) {
                menuDAO.deleteItem(id); // Delete it from the database
            }
            
            // Redirect straight back to the Admin Dashboard
            response.sendRedirect(request.getContextPath() + "/MenuServlet?view=admin");
            return; // Stop the rest of the doGet method from running!
        }
        
        // --- 2. NORMAL PAGE LOADING ---
        List<MenuItem> menuList = menuDAO.getAllItems();
        request.setAttribute("menuList", menuList);
        
        String view = request.getParameter("view");
        
        if ("admin".equals(view)) {
            request.getRequestDispatcher("admin_menu.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("menu.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            // The Add Item form uses POST, so it stays here!
            if ("add".equals(action)) {
                String itemId = request.getParameter("itemId");
                
                // Auto-generate ID if missing
                if (itemId == null || itemId.trim().isEmpty()) {
                    int randomNum = (int)(Math.random() * 900) + 100; 
                    itemId = "M-" + randomNum; 
                }
                
                String name = request.getParameter("name");
                String category = request.getParameter("category");
                String priceStr = request.getParameter("price");
                String status = request.getParameter("status");
                
                double price = 0.0;
                if (priceStr != null && !priceStr.trim().isEmpty()) {
                    price = Double.parseDouble(priceStr.trim());
                }
                
                if (status == null || status.trim().isEmpty()) {
                    status = "Available";
                }
                
                MenuItem newItem = new MenuItem(itemId, name, category, price, status);
                menuDAO.addItem(newItem);
            }
            
        } catch (Exception e) {
            System.out.println("Error processing menu action: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Redirect back to admin view after adding an item
        response.sendRedirect(request.getContextPath() + "/MenuServlet?view=admin");
    }
}
package com.tap.Servlet;

import java.io.IOException;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// @WebServlet("/cart") // REMOVE THIS LINE
public class CartServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        if ("ADD".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            String itemName = req.getParameter("itemName");
            double price = Double.parseDouble(req.getParameter("price"));
            CartItem item = new CartItem(menuId, itemName, 1, price);
            cart.addItemtoCart(item);
             // Redirect back to the menu of the current restaurant
            String restaurantId = req.getParameter("restaurantId");
            resp.sendRedirect(req.getContextPath() + "/menu?restaurantId=" + restaurantId);
            return; // Important to stop further execution
            
        } else if ("UPDATE".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            int quantity = Integer.parseInt(req.getParameter("quantity"));
            cart.updateItemtoCart(menuId, quantity);
        } else if ("REMOVE".equals(action)) {
            int menuId = Integer.parseInt(req.getParameter("menuId"));
            cart.deleteCartItem(menuId);
        }

        session.setAttribute("cart", cart);
        // For update and remove, redirect back to the cart page
        resp.sendRedirect(req.getContextPath() + "/cart.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // This is for viewing the cart
        req.getRequestDispatcher("cart.jsp").forward(req, resp);
    }
}


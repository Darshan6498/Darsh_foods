package com.tap.Servlet;

import java.io.IOException;
import java.sql.Timestamp;
import com.tap.DAOimpl.DAOOrderItemsImpl;
import com.tap.DAOimpl.DAOOrdersImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItems;
import com.tap.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class OrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null || cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        DAOOrdersImpl orderDAO = new DAOOrdersImpl();
        DAOOrderItemsImpl orderItemsDAO = new DAOOrderItemsImpl();
        
        // Step 1: Create the Order
        // Note: A more robust implementation might get the restaurantId from the cart itself.
        Order order = new Order(
            user.getUserId(), 
            0, 
            new Timestamp(System.currentTimeMillis()), 
            cart.getTotal(), 
            "Pending", 
            request.getParameter("paymentMethod")
        );
        
        // Add the order and get the generated orderId
        int orderId = orderDAO.addOrder(order);

        // Step 2: Create the OrderItems
        if (orderId > 0) {
            for (CartItem cartItem : cart.getItems().values()) {
                OrderItems orderItem = new OrderItems(
                    orderId, 
                    cartItem.getId(), 
                    cartItem.getQuantity(), 
                    cartItem.getPrice() * cartItem.getQuantity()
                );
                orderItemsDAO.addOrderItem(orderItem);
            }
        }
        
        // Step 3: Clear the cart and redirect to the new success page
        cart.clearCart();
        session.setAttribute("cart", cart);
        session.setAttribute("latestOrderId", orderId);
        
        // Redirect to the new, improved success page
        response.sendRedirect(request.getContextPath() + "/order_success.jsp");
    }
}


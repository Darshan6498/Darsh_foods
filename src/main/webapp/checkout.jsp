<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem, com.tap.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - DarshFoods</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary-color: #7f5af0; /* Purple */
            --secondary-color: #2cb67d; /* Green for buttons */
            --background-color: #f4f4f9;
            --card-background: #ffffff;
            --text-color: #242424;
            --nav-text-color: #fffffe;
            --footer-background: #16161a;
            --border-color: #e5e5e5;
        }
        body {
            font-family: 'Poppins', sans-serif;
            background-color: var(--background-color);
            color: var(--text-color);
            margin: 0;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }
        .main-content {
            flex: 1;
            padding: 2rem;
        }
        .navbar {
            background: linear-gradient(90deg, #7f5af0, #9d87f5);
            padding: 1rem 2rem;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
            position: sticky;
            top: 0;
            z-index: 1000;
        }
        .navbar-brand {
            font-size: 1.75rem; font-weight: 700; color: var(--nav-text-color); text-decoration: none;
        }
        .nav-links a, .nav-links span {
            color: var(--nav-text-color); text-decoration: none; margin-left: 1.5rem; font-weight: 500; transition: opacity 0.3s ease;
        }
        .nav-links a:hover { opacity: 0.8; }
        .page-header {
            text-align: center;
            padding-bottom: 2.5rem;
        }
        .page-header h1 {
            font-size: 2.5rem;
            color: var(--primary-color);
            margin: 0;
            font-weight: 700;
        }
        .checkout-container {
            display: flex;
            justify-content: center;
            gap: 2rem;
            max-width: 1200px;
            margin: 0 auto;
            align-items: flex-start;
        }
        .card {
            background-color: var(--card-background);
            border-radius: 12px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.05);
            padding: 2rem;
        }
        .order-summary {
            flex: 2;
        }
        .delivery-details {
            flex: 1;
        }
        h2 {
            font-size: 1.5rem;
            font-weight: 600;
            border-bottom: 2px solid var(--border-color);
            padding-bottom: 1rem;
            margin-top: 0;
            margin-bottom: 1.5rem;
        }
        .summary-item {
            display: flex;
            justify-content: space-between;
            margin-bottom: 1rem;
            font-size: 1rem;
        }
        .total {
            font-weight: bold;
            font-size: 1.25rem;
            border-top: 2px solid var(--border-color);
            padding-top: 1rem;
            margin-top: 1rem;
        }
        .delivery-info p {
            margin: 0 0 1rem 0;
        }
        .payment-method label {
             margin-left: 0.5rem;
        }
        .place-order-btn {
            width: 100%;
            padding: 1rem;
            background-color: var(--secondary-color);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 1.1rem;
            font-weight: 600;
            cursor: pointer;
            margin-top: 1.5rem;
            transition: opacity 0.3s ease;
        }
        .place-order-btn:hover {
            opacity: 0.85;
        }
        .footer {
            background-color: var(--footer-background);
            color: var(--nav-text-color);
            text-align: center;
            padding: 1.5rem;
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/home" class="navbar-brand">DarshFoods</a>
        <div class="nav-links">
            <% if (session.getAttribute("user") != null) { 
                User user = (User)session.getAttribute("user");
            %>
                <span>Welcome, <%= user.getUserName() %></span>
                <a href="${pageContext.request.contextPath}/cart">Cart</a>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            <% } else { %>
                <a href="${pageContext.request.contextPath}/login.jsp">Sign In</a>
            <% } %>
        </div>
    </nav>
    <div class="main-content">
        <div class="page-header">
            <h1>Checkout</h1>
        </div>
        <div class="checkout-container">
            <div class="card order-summary">
                <h2>Order Summary</h2>
                <% 
                    Cart cart = (Cart)session.getAttribute("cart");
                    if (cart != null && !cart.getItems().isEmpty()) {
                        for(CartItem item : cart.getItems().values()) {
                %>
                    <div class="summary-item">
                        <span><%= item.getName() %> (x<%= item.getQuantity() %>)</span>
                        <span>₹<%= item.getPrice() * item.getQuantity() %></span>
                    </div>
                <% 
                        }
                %>
                    <div class="summary-item total">
                        <span>TOTAL</span>
                        <span>₹<%= cart.getTotal() %></span>
                    </div>
                <% 
                    } else {
                %>
                    <p>Your cart is empty.</p>
                <%
                    }
                %>
            </div>

            <div class="card delivery-details">
                <form action="${pageContext.request.contextPath}/order" method="post">
                    <h2>Delivery Details</h2>
                     <div class="delivery-info">
                    <% 
                        User user = (User)session.getAttribute("user");
                        if(user != null) {
                    %>
                        <p><strong>Name:</strong> <%= user.getUserName() %></p>
                        <p><strong>Address:</strong> <%= user.getAddress() %></p>
                        <p><strong>Phone:</strong> <%= user.getPhone() %></p>
                    <% 
                        } 
                    %>
                    </div>
                    
                    <h2>Payment Method</h2>
                    <div class="payment-method">
                        <input type="radio" id="cod" name="paymentMethod" value="COD" checked>
                        <label for="cod">Cash on Delivery</label><br>
                        <input type="radio" id="credit" name="paymentMethod" value="Credit" disabled style="margin-top: 0.5rem;">
                        <label for="credit">Credit/Debit Card (Not available)</label>
                    </div>
                    <button type="submit" class="place-order-btn">Place Order</button>
                </form>
            </div>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 DarshFoods. All rights reserved.</p>
    </footer>
</body>
</html>


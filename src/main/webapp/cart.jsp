<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem, com.tap.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Cart - DarshFoods</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary-color: #7f5af0; /* Purple */
            --secondary-color: #2cb67d; /* Green for buttons */
            --danger-color: #ef4444; /* Red for remove button */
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
            padding: 2.5rem 1rem;
        }
        .page-header h1 {
            font-size: 2.5rem;
            color: var(--primary-color);
            margin: 0;
            font-weight: 700;
        }
        .cart-container {
            max-width: 900px;
            margin: 0 auto 2rem;
            padding: 2rem;
            background-color: var(--card-background);
            border-radius: 12px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.05);
        }
        .cart-item {
            display: grid;
            grid-template-columns: 3fr 1fr 1.5fr 1fr 1fr;
            align-items: center;
            gap: 1rem;
            padding: 1rem 0;
            border-bottom: 1px solid var(--border-color);
        }
        .cart-item:last-child {
            border-bottom: none;
        }
        .cart-header {
            font-weight: 600;
            color: #555;
            padding-bottom: 1rem;
        }
        /* New Quantity Control Styles */
        .quantity-control {
            display: flex;
            align-items: center;
            justify-content: center;
            border: 1px solid var(--border-color);
            border-radius: 8px;
        }
        .quantity-btn {
            background: none;
            border: none;
            cursor: pointer;
            font-size: 1.2rem;
            font-weight: 600;
            color: var(--primary-color);
            padding: 0.5rem 0.75rem;
        }
        .quantity-display {
            font-weight: 500;
            padding: 0 0.5rem;
        }

        /* Updated Button Styles */
        .remove-btn, .checkout-btn {
            padding: 0.6rem 1rem;
            border: none;
            border-radius: 6px;
            color: white;
            font-weight: 500;
            cursor: pointer;
            transition: opacity 0.3s ease, background-color 0.3s ease;
        }
        .remove-btn {
            background-color: transparent;
            color: var(--text-color);
            border: 1px solid var(--border-color);
            font-weight: 500;
        }
        .remove-btn:hover {
            background-color: var(--danger-color);
            color: white;
            border-color: var(--danger-color);
        }
        
        .checkout-btn {
            display: block;
            width: 100%;
            max-width: 300px;
            margin: 2rem auto 0;
            padding: 1rem;
            font-size: 1.1rem;
            font-weight: 600;
            background-color: var(--secondary-color);
        }
        .checkout-btn:hover {
            opacity: 0.85;
        }
        .cart-summary {
            text-align: right;
            margin-top: 2rem;
            font-size: 1.25rem;
            font-weight: 600;
        }
        .empty-cart {
            text-align: center;
            padding: 3rem;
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
            <h1>Your Shopping Cart</h1>
        </div>

        <div class="cart-container">
            <% 
                Cart cart = (Cart)session.getAttribute("cart");
                if (cart != null && !cart.getItems().isEmpty()) {
            %>
                <div class="cart-item cart-header">
                    <div>Item</div>
                    <div>Price</div>
                    <div style="text-align:center;">Quantity</div>
                    <div style="text-align:center;">Total</div>
                    <div style="text-align:center;">Action</div>
                </div>

                <% for(CartItem item : cart.getItems().values()) { %>
                    <div class="cart-item">
                        <div><%= item.getName() %></div>
                        <div>₹<%= item.getPrice() %></div>
                        
                        <!-- New Quantity Control -->
                        <div>
                            <div class="quantity-control">
                                <button type="button" class="quantity-btn" onclick="changeQuantity('<%= item.getId() %>', -1)">-</button>
                                <span class="quantity-display"><%= item.getQuantity() %></span>
                                <button type="button" class="quantity-btn" onclick="changeQuantity('<%= item.getId() %>', 1)">+</button>
                            </div>
                        </div>

                        <div style="text-align:center;">₹<%= item.getPrice() * item.getQuantity() %></div>
                        <div style="text-align:center;">
                            <form action="${pageContext.request.contextPath}/cart" method="post">
                                <input type="hidden" name="action" value="REMOVE">
                                <input type="hidden" name="menuId" value="<%= item.getId() %>">
                                <button type="submit" class="remove-btn">Remove</button>
                            </form>
                        </div>
                    </div>
                     <!-- Hidden form for quantity updates -->
                    <form id="updateForm_<%= item.getId() %>" action="${pageContext.request.contextPath}/cart" method="post" style="display: none;">
                        <input type="hidden" name="action" value="UPDATE">
                        <input type="hidden" name="menuId" value="<%= item.getId() %>">
                        <input type="hidden" id="quantityInput_<%= item.getId() %>" name="quantity" value="<%= item.getQuantity() %>">
                    </form>
                <% } %>
                <div class="cart-summary">
                    Grand Total: ₹<%= cart.getTotal() %>
                </div>
                <form action="${pageContext.request.contextPath}/checkout" method="get">
                     <button type="submit" class="checkout-btn">Proceed to Checkout</button>
                </form>
            <% 
                } else {
            %>
                <div class="empty-cart">
                    <h2>Your cart is empty.</h2>
                    <p>Looks like you haven't added anything to your cart yet.</p>
                </div>
            <%
                }
            %>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 DarshFoods. All rights reserved.</p>
    </footer>

    <script>
        function changeQuantity(menuId, change) {
            const quantityInput = document.getElementById('quantityInput_' + menuId);
            let currentQuantity = parseInt(quantityInput.value, 10);
            let newQuantity = currentQuantity + change;

            if (newQuantity >= 1) {
                quantityInput.value = newQuantity;
                document.getElementById('updateForm_' + menuId).submit();
            }
        }
    </script>
</body>
</html>


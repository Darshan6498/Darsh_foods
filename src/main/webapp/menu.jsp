<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Menu, com.tap.model.User, com.tap.model.Cart, com.tap.model.CartItem" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu - DarshFoods</title>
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
            margin: 0 0 1rem 0;
            font-weight: 700;
        }
        .search-bar {
            max-width: 500px;
            margin: 0 auto;
            position: relative;
        }
        .search-input {
            width: 100%;
            padding: 0.8rem 1rem;
            border-radius: 2rem;
            border: 2px solid var(--border-color);
            font-size: 1rem;
            font-family: 'Poppins', sans-serif;
        }
        .search-input:focus {
             outline: none;
             border-color: var(--primary-color);
        }
        .grid-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 2rem;
            padding: 0 2rem 2rem 2rem;
            max-width: 1400px;
            margin: 0 auto;
        }
        .item-card {
            background-color: var(--card-background);
            width: 300px;
            border-radius: 12px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.05);
            overflow: hidden;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            display: flex;
            flex-direction: column;
        }
        .item-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 12px 24px rgba(0,0,0,0.1);
        }
        .item-card img {
            width: 100%;
            height: 200px;
            object-fit: cover;
        }
        .card-details {
            padding: 1.5rem;
            display: flex;
            flex-direction: column;
            flex-grow: 1; /* Key for button alignment */
        }
        .card-name {
            font-size: 1.25rem;
            font-weight: 600;
            margin: 0 0 5px 0;
        }
        .card-price {
            font-size: 1.1rem;
            font-weight: 600;
            color: var(--primary-color);
            margin-bottom: 10px;
        }
        .card-description {
            font-size: 0.9rem;
            color: #555;
            margin-bottom: 1rem;
            flex-grow: 1; /* Pushes button down */
        }
        .add-to-cart-btn {
            background-color: transparent;
            color: var(--secondary-color);
            border: 2px solid var(--secondary-color);
            padding: 0.75rem 1rem;
            border-radius: 8px;
            cursor: pointer;
            font-weight: 600;
            text-align: center;
            transition: background-color 0.3s ease, color 0.3s ease;
            width: 100%;
            font-size: 1rem;
        }
        .add-to-cart-btn:hover {
            background-color: var(--secondary-color);
            color: white;
        }
        .quantity-control {
            display: flex;
            align-items: center;
            justify-content: space-between;
            border: 2px solid var(--secondary-color);
            border-radius: 8px;
            padding: 0.1rem;
            width: 100%;
            box-sizing: border-box;
        }
        .quantity-btn {
            background: none;
            border: none;
            cursor: pointer;
            font-size: 1.5rem;
            font-weight: 400;
            color: var(--secondary-color);
            padding: 0.5rem 1rem;
        }
        .quantity-display {
            font-weight: 600;
            font-size: 1.1rem;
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
            <h1>Our Menu</h1>
             <div class="search-bar">
                <input type="text" id="menuSearch" class="search-input" placeholder="Search for food...">
            </div>
        </div>
        <div id="menuGrid" class="grid-container">
             <%   
                List<Menu> menus = (List<Menu>)request.getAttribute("allMenuByRestaurant");
                if(menus != null && !menus.isEmpty()) {
                    for(Menu menu : menus) {
            %>
                <div class="item-card">
                    <img src="<%= menu.getItemImage() %>" alt="Image of <%= menu.getItemName() %>">
                    <div class="card-details">
                        <h4 class="card-name"><%= menu.getItemName() %></h4>
                        <p class="card-price">₹<%= menu.getPrice() %></p>
                        <p class="card-description"><%= menu.getDescription() %></p>
                        
                        <%
                            Cart cart = (Cart)session.getAttribute("cart");
                            CartItem currentItemInCart = null;
                            if (cart != null) {
                                currentItemInCart = cart.getItems().get(menu.getMenuId());
                            }
                        
                            if (currentItemInCart != null) {
                        %>
                            <div class="quantity-control">
                                <button type="button" class="quantity-btn" onclick="changeQuantity('<%= menu.getMenuId() %>', -1, '<%= menu.getRestaurantId() %>')">-</button>
                                <span class="quantity-display"><%= currentItemInCart.getQuantity() %></span>
                                <button type="button" class="quantity-btn" onclick="changeQuantity('<%= menu.getMenuId() %>', 1, '<%= menu.getRestaurantId() %>')">+</button>
                            </div>
                            <form id="updateForm_<%= menu.getMenuId() %>" action="${pageContext.request.contextPath}/cart" method="post" style="display: none;">
                                <input type="hidden" name="action" value="UPDATE">
                                <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">
                                <input type="hidden" name="menuId" value="<%= menu.getMenuId() %>">
                                <input type="hidden" id="quantityInput_<%= menu.getMenuId() %>" name="quantity" value="<%= currentItemInCart.getQuantity() %>">
                            </form>
                        <%
                            } else {
                        %>
                             <form action="${pageContext.request.contextPath}/cart" method="post">
                                <input type="hidden" name="action" value="ADD">
                                <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">
                                <input type="hidden" name="menuId" value="<%= menu.getMenuId() %>">
                                <input type="hidden" name="itemName" value="<%= menu.getItemName() %>">
                                <input type="hidden" name="price" value="<%= menu.getPrice() %>">
                                <button type="submit" class="add-to-cart-btn">ADD</button>
                            </form>
                        <%
                            }
                        %>
                    </div>
                </div>
            <%
                    }
                }
            %>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 DarshFoods. All rights reserved.</p>
    </footer>

    <script>
        document.getElementById('menuSearch').addEventListener('keyup', function() {
            let searchTerm = this.value.toLowerCase();
            let menuCards = document.querySelectorAll('#menuGrid .item-card');

            menuCards.forEach(function(card) {
                let itemName = card.querySelector('.card-name').textContent.toLowerCase();
                if (itemName.includes(searchTerm)) {
                    card.style.display = 'flex';
                } else {
                    card.style.display = 'none';
                }
            });
        });

        function changeQuantity(menuId, change, restaurantId) {
            const quantityInput = document.getElementById('quantityInput_' + menuId);
            let currentQuantity = parseInt(quantityInput.value, 10);
            let newQuantity = currentQuantity + change;

            if (newQuantity === 0) {
                // If quantity becomes 0, we treat it as a remove action
                const removeForm = document.createElement('form');
                removeForm.method = 'post';
                removeForm.action = '${pageContext.request.contextPath}/cart';
                removeForm.style.display = 'none';

                const actionInput = document.createElement('input');
                actionInput.type = 'hidden';
                actionInput.name = 'action';
                actionInput.value = 'REMOVE';
                removeForm.appendChild(actionInput);
                
                const menuIdInput = document.createElement('input');
                menuIdInput.type = 'hidden';
                menuIdInput.name = 'menuId';
                menuIdInput.value = menuId;
                removeForm.appendChild(menuIdInput);
                
                const restaurantIdInput = document.createElement('input');
                restaurantIdInput.type = 'hidden';
                restaurantIdInput.name = 'restaurantId';
                restaurantIdInput.value = restaurantId;
                removeForm.appendChild(restaurantIdInput);

                document.body.appendChild(removeForm);
                removeForm.submit();

            } else if (newQuantity >= 1) {
                quantityInput.value = newQuantity;
                document.getElementById('updateForm_' + menuId).submit();
            }
        }
    </script>
</body>
</html>


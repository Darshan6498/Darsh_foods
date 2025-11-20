<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Restaurant, com.tap.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - DarshFoods</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary-color: #7f5af0; /* Purple */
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
        /* New Search Bar Styles */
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
            text-decoration: none;
            color: inherit;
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
        }
        .card-name {
            font-size: 1.25rem;
            font-weight: 600;
            margin: 0 0 10px 0;
        }
        .card-info {
            font-size: 0.9rem;
            color: #555;
            margin-bottom: 5px;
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
            <h1>Our Restaurants</h1>
            <div class="search-bar">
                <input type="text" id="restaurantSearch" class="search-input" placeholder="Search for restaurants...">
            </div>
        </div>
        <div id="restaurantGrid" class="grid-container">
            <% 
                List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("allRestaurant");
                if(restaurants != null && !restaurants.isEmpty()) {
                    for(Restaurant restaurant : restaurants) {
            %>
                <a href="${pageContext.request.contextPath}/menu?restaurantId=<%=restaurant.getRestaurantId() %>" class="item-card">
                    <img src="<%= restaurant.getImagePath() %>" alt="Image of <%= restaurant.getName() %>">
                    <div class="card-details">
                        <div class="card-name"><%= restaurant.getName() %></div>
                        <div class="card-info">Rating: <%= restaurant.getRating() %> ★</div>
                        <div class="card-info">ETA: <%= restaurant.getEta() %> mins</div>
                        <div class="card-info"><%= restaurant.getAddress() %></div>
                    </div>
                </a>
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
        document.getElementById('restaurantSearch').addEventListener('keyup', function() {
            let searchTerm = this.value.toLowerCase();
            let restaurantCards = document.querySelectorAll('#restaurantGrid .item-card');

            restaurantCards.forEach(function(card) {
                let restaurantName = card.querySelector('.card-name').textContent.toLowerCase();
                if (restaurantName.includes(searchTerm)) {
                    card.style.display = 'flex';
                } else {
                    card.style.display = 'none';
                }
            });
        });
    </script>
</body>
</html>


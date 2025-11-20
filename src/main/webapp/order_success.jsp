<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Successful - DarshFoods</title>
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
            display: flex;
            align-items: center;
            justify-content: center;
            text-align: center;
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
        .success-container {
            background-color: var(--card-background);
            padding: 3rem 4rem;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0,0,0,0.1);
            max-width: 500px;
        }
        .success-container h1 {
            color: var(--secondary-color);
            font-size: 2.5rem;
            margin-top: 0;
            margin-bottom: 1rem;
        }
        .success-container p {
            font-size: 1.1rem;
            color: #555;
            margin-bottom: 2rem;
        }
        .action-buttons {
            display: flex;
            gap: 1rem;
            justify-content: center;
        }
        .action-btn {
            text-decoration: none;
            padding: 0.8rem 1.5rem;
            border-radius: 8px;
            font-weight: 600;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .home-btn {
            background-color: var(--primary-color);
            color: white;
        }
        .order-again-btn {
            background-color: transparent;
            color: var(--primary-color);
            border: 2px solid var(--primary-color);
        }
        .action-btn:hover {
             transform: translateY(-3px);
             box-shadow: 0 4px 8px rgba(0,0,0,0.1);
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
        <div class="success-container">
            <h1>Thank You!</h1>
            <p>Your order has been placed successfully.</p>
            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/home" class="action-btn home-btn">Go to Home</a>
                <a href="${pageContext.request.contextPath}/home" class="action-btn order-again-btn">Order Again</a>
            </div>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 DarshFoods. All rights reserved.</p>
    </footer>
</body>
</html>


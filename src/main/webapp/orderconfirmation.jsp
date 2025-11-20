<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Confirmation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }
        .navbar {
            background-color: #ffffff;
            padding: 15px 30px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar-brand {
            font-size: 1.5rem;
            font-weight: bold;
            color: #d9534f;
            text-decoration: none;
        }
        .nav-links a {
            color: #555;
            text-decoration: none;
            margin-left: 20px;
        }
        .container {
            text-align: center;
            margin: 50px auto;
            padding: 40px;
            background-color: white;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            border-radius: 8px;
            max-width: 600px;
            flex: 1;
        }
        .success-icon {
            font-size: 5rem;
            color: #28a745;
        }
        h1 {
            color: #333;
            margin-top: 20px;
        }
        p {
            color: #555;
            font-size: 1.1rem;
        }
        .home-button {
            display: inline-block;
            margin-top: 30px;
            padding: 12px 25px;
            background-color: #d9534f;
            color: white;
            text-decoration: none;
            font-weight: bold;
            border-radius: 5px;
            transition: background-color 0.2s;
        }
        .home-button:hover {
            background-color: #c9302c;
        }
        .footer {
            background-color: #333;
            color: white;
            text-align: center;
            padding: 20px;
            width: 100%;
        }
    </style>
</head>
<body>

    <nav class="navbar">
        <a href="home" class="navbar-brand">DarshFoods</a>
        <div class="nav-links">
            <a href="home">Home</a>
            <a href="#">Offers</a>
            <a href="#">Help</a>
            <a href="#">Sign In</a>
            <a href="cart.jsp">Cart</a>
        </div>
    </nav>

    <div class="container">
        <div class="success-icon">&#10004;</div>
        <h1>Thank You!</h1>
        <p>Your order has been placed successfully.</p>
        <p>We've received it and will start preparing it shortly.</p>
        <a href="home" class="home-button">Continue Shopping</a>
    </div>

    <footer class="footer">
        <p>&copy; 2025 DarshFoods. All rights reserved.</p>
    </footer>

</body>
</html>

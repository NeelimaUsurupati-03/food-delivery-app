<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.food.Model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Profile - FoodVerse</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: "Poppins", sans-serif; }
        body { background: #ffffff; color: #1a1a1a; }

        /* NAVBAR GLASS - Same as Restaurant.jsp */
        .navbar {
            position: sticky; top: 0; width: 100%; padding: 16px 6%;
            display: flex; justify-content: space-between; align-items: center;
            background: rgba(255,255,255,0.8); backdrop-filter: blur(20px);
            border-bottom: 1px solid #f0f0f0; z-index: 999;
        }
        .logo { font-size: 28px; font-weight: 800; color: #1a1a1a; }
        .logo span { color: #ff2d55; }
        .nav-links { display: flex; gap: 30px; }
        .nav-links a { color: #3d4152; text-decoration: none; font-weight: 500; font-size: 16px; transition: 0.2s; }
        .nav-links a:hover { color: #ff2d55; }

        /* RED SEARCH BAR BG - Same as Restaurant.jsp */
        .red-banner { background: #ff2d55; padding: 30px 6%; }

        .profile-wrapper { max-width: 800px; margin: 40px auto; padding: 0 6%; }
        
        /* CARDS - Same white card style */
        .profile-header {
            background: #fff;
            border-radius: 16px;
            padding: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            border: 1px solid #f0f0f0;
            display: flex;
            align-items: center;
            gap: 25px;
            margin-bottom: 20px;
        }
        .avatar {
            width: 100px;
            height: 100px;
            background: linear-gradient(135deg, #ff2d55, #ff6b9d); /* Red gradient */
            color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 40px;
            font-weight: 800;
        }
        .user-info h2 { color: #282c3f; font-size: 28px; font-weight: 700; margin-bottom: 5px; }
        .user-info p { color: #686b78; font-size: 14px; font-weight: 500; }
        
        .details-card {
            background: #fff;
            border-radius: 16px;
            padding: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            border: 1px solid #f0f0f0;
        }
        .section-title {
            color: #282c3f;
            font-size: 24px;
            font-weight: 700;
            margin-bottom: 20px;
        }
        .detail-row {
            display: flex;
            padding: 15px 0;
            border-bottom: 1px solid #f0f0f0;
        }
        .detail-row:last-child { border-bottom: none; }
        .detail-label { width: 150px; color: #686b78; font-weight: 600; font-size: 14px; }
        .detail-label i { color: #ff2d55; margin-right: 8px; width: 20px; } /* Red icon */
        .detail-value { color: #282c3f; font-weight: 600; flex: 1; font-size: 14px; }
        
        /* BUTTON - Same Red as View Menu */
        .btn-group { margin-top: 25px; display: flex; gap: 15px; }
        .btn {
            padding: 12px 25px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 700;
            border: none;
            cursor: pointer;
            font-size: 14px;
            transition: 0.2s;
        }
        .btn-orange { background: #ff2d55; color: white; } /* Red button */
        .btn-orange:hover { background: #e02145; }
        .btn-outline { background: white; color: #ff2d55; border: 2px solid #ff2d55; }
        .btn-outline:hover { background: #fff0f3; }

        /* FOOTER - Same as Restaurant.jsp */
        footer { background: #000; color: #fff; padding: 40px 6%; text-align: center; margin-top: 50px; }
    </style>
</head>
<body>

<%
User user = (User) request.getAttribute("user");
if(user == null) {
    response.sendRedirect("Login.html");
    return;
}
String firstLetter = user.getUserName().substring(0,1).toUpperCase();
%>

<nav class="navbar">
    <div class="logo">Food<span>Verse</span></div>
    <div class="nav-links">
        <a href="callRestaurantServlet">Home</a>
        <a href="callRestaurantServlet">Restaurants</a>
        <a href="Cart.jsp">Cart</a>
        <a href="RestaurantProfileServlet">Profile</a>
        <a href="OrderHistoryServlet">My Orders</a>
    </div>
</nav>

<div class="red-banner"></div> <!-- Red bar like search section -->

<div class="profile-wrapper">
    <div class="profile-header">
        <div class="avatar"><%= firstLetter %></div>
        <div class="user-info">
            <h2><%= user.getUserName() %></h2>
            <p><%= user.getEmail() %></p>
        </div>
    </div>

    <div class="details-card">
        <h3 class="section-title">Account Information</h3>
        
        <div class="detail-row">
            <div class="detail-label"><i class="fa-solid fa-envelope"></i> Email</div>
            <div class="detail-value"><%= user.getEmail() %></div>
        </div>

        <div class="detail-row">
            <div class="detail-label"><i class="fa-solid fa-location-dot"></i> Address</div>
            <div class="detail-value"><%= user.getAddress() %></div>
        </div>

        <div class="detail-row">
            <div class="detail-label"><i class="fa-solid fa-id-badge"></i> User ID</div>
            <div class="detail-value">#<%= user.getUserID() %></div>
        </div>

        <div class="btn-group">
            <a href="callRestaurantServlet" class="btn btn-orange"><i class="fa-solid fa-utensils"></i> Browse Restaurants</a>
            <a href="OrderHistoryServlet" class="btn btn-outline">Order History</a>
        </div>
    </div>
</div>

<footer>
    <p>© 2025 FoodVerse. Made with ❤️ for Food Lovers</p>
</footer>

</body>
</html>
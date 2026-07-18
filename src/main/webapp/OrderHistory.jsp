<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.food.Model.OrderTable" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders - FoodVerse</title>
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet" />
<style>
    * {margin: 0; padding: 0; box-sizing: border-box; font-family: "Poppins", sans-serif;}
    body {background: #ffffff; padding: 0 0 50px 0;}
    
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
    
    /* RED BANNER */
    .red-banner { background: #ff2d55; padding: 30px 6%; text-align: center; }
    .page-title {font-size: 32px; font-weight: 700; color: white; }
    
    /* Container */
    .container {max-width: 900px; margin: 30px auto; padding: 0 6%;}
    
    /* Order Card - Same as Restaurant card */
    .order-card {
        background: #fff; 
        border-radius: 16px; 
        padding: 20px; 
        margin-bottom: 20px; 
        border: 1px solid #f0f0f0;
        transition: 0.3s;
    }
    .order-card:hover {
        transform: translateY(-4px);
        box-shadow: 0 15px 30px rgba(0,0,0,0.08);
        border-color: #e0e0e0;
    }
    
    .order-header {
        display: flex; 
        justify-content: space-between; 
        align-items: center;
        border-bottom: 1px dashed #f0f0f0; 
        padding-bottom: 15px; 
        margin-bottom: 15px;
    }
    .order-id {font-size: 16px; font-weight: 700; color: #282c3f;}
    .order-date {font-size: 13px; color: #686b78; font-weight: 500;}
    
    .order-body {display: flex; justify-content: space-between; align-items: center;}
    .order-details p {margin: 6px 0; font-size: 14px; color: #535665;}
    .order-details b {color: #282c3f;}
    
    .order-amount {text-align: right;}
    .amount {font-size: 24px; font-weight: 700; color: #ff2d55;} /* Red amount */
    .amount-label {font-size: 12px; color: #686b78; font-weight: 600;}
    
    .status {
        display: inline-block; 
        padding: 5px 12px; 
        border-radius: 6px; 
        font-size: 12px; 
        font-weight: 700; 
        margin-top: 8px;
        text-transform: uppercase;
    }
    .status.pending {background: #fff8e1; color: #ff8f00; border: 1px solid #ffe082;}
    .status.delivered {background: #e8f5e9; color: #2e7d32; border: 1px solid #a5d6a7;}
    .status.cancelled {background: #ffebee; color: #c62828; border: 1px solid #ef9a9a;}
    
    /* No Orders Box + Button */
    .no-orders {
        text-align: center; 
        padding: 80px 20px; 
        background: #fff; 
        border-radius: 16px; 
        font-size: 18px; 
        color: #686b78;
        border: 1px solid #f0f0f0;
    }
    .go-btn {
        margin-top: 20px;
        padding: 12px 30px;
        background: #ff2d55; /* Same red as View Menu */
        color: white;
        border-radius: 8px;
        text-decoration: none;
        font-weight: 700;
        font-size: 16px;
        display: inline-block;
        transition: 0.2s;
    }
    .go-btn:hover {
        background: #e02145;
        box-shadow: 0 4px 12px rgba(255, 45, 85, 0.3);
        transform: translateY(-2px);
    }
    
    /* FOOTER */
    footer { background: #000; color: #fff; padding: 40px 6%; text-align: center; margin-top: 50px; }
</style>
</head>
<body>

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

<div class="red-banner">
    <h2 class="page-title">My Orders</h2>
</div>

<div class="container">

<%
	List<OrderTable> orderList = (List<OrderTable>) request.getAttribute("orderList");
	
	if(orderList == null || orderList.isEmpty()){
%>
	<div class="no-orders">
        You haven't placed any orders yet 😔<br>
        Order something delicious!
        <br>
        <!-- GO TO RESTAURANTS BUTTON ADDED -->
        <a href="callRestaurantServlet" class="go-btn">Go to Restaurants</a>
    </div>
<%
	} else {
		for(OrderTable order : orderList){
			String status = order.getStatus();
			String statusClass = "pending";
			if(status.equalsIgnoreCase("Delivered")) statusClass = "delivered";
			else if(status.equalsIgnoreCase("Cancelled")) statusClass = "cancelled";
%>
	<div class="order-card">
			<div class="order-header">
				<div class="order-id">ORDER #<%= order.getOrderID() %></div>
				<div class="order-date"><%= order.getOrderDate() %></div>
			</div>
			
			<div class="order-body">
				<div class="order-details">
					<p><b>Restaurant ID:</b> <%= order.getRestaurantID() %></p>
					<p><span class="status <%= statusClass %>"><%= status %></span></p>
				</div>
				<div class="order-amount">
					<div class="amount-label">TOTAL</div>
					<div class="amount">₹<%= order.getTotalAmount() %></div>
				</div>
			</div>
	</div>
<%
	}
	}
%>
</div>

<footer>
    <p>© 2025 FoodVerse. Made with ❤️ for Food Lovers</p>
</footer>

</body>
</html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.food.Model.Restaurant"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>FoodVerse - Order Food Online</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet" />

<style>
* { margin: 0; padding: 0; box-sizing: border-box; font-family: "Poppins", sans-serif; }
body { background: #ffffff; color: #1a1a1a; }

/* NAVBAR GLASS */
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
.nav-btns { display: flex; gap: 12px; }
.login-btn { padding: 10px 20px; border-radius: 8px; color: #282c3f; text-decoration: none; font-weight: 600; }
.signup-btn { padding: 10px 20px; background: #ff2d55; color: white; border-radius: 8px; text-decoration: none; font-weight: 600; }

/* SEARCH BAR */
.search-wrap { background: #ff2d55; padding: 40px 6%; }
.search-box { max-width: 800px; margin: auto; background: white; border-radius: 12px; display: flex; padding: 6px; box-shadow: 0 10px 40px rgba(0,0,0,0.1); }
.search-box input { flex: 1; border: none; outline: none; padding: 16px 20px; font-size: 16px; }
.search-box button { background: #ff2d55; border: none; padding: 16px 35px; border-radius: 8px; color: white; font-weight: 700; cursor: pointer; font-size: 16px; }

/* SECTION */
.container { padding: 50px 6%; }
.section-title { font-size: 32px; font-weight: 700; margin-bottom: 30px; color: #282c3f; }

/* RESTAURANT GRID - MODERN CARDS */
.restaurant-grid {
	display: grid;
	grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
	gap: 30px;
}
.restaurant-card {
	background: #fff;
	border-radius: 16px;
	overflow: hidden;
	cursor: pointer;
	transition: 0.3s;
	border: 1px solid #f0f0f0;
}
.restaurant-card:hover {
	transform: translateY(-6px);
	box-shadow: 0 15px 30px rgba(0,0,0,0.08);
	border-color: #e0e0e0;
}
.img-wrap { position: relative; height: 200px; overflow: hidden; }
.img-wrap img { width: 100%; height: 100%; object-fit: cover; transition: 0.4s; }
.restaurant-card:hover .img-wrap img { transform: scale(1.08); }

.badge {
	position: absolute; top: 12px; left: 12px;
	background: linear-gradient(135deg, #ff2d55, #ff6b9d);
	color: white; padding: 6px 12px; border-radius: 6px;
	font-size: 12px; font-weight: 700;
}
.time-badge {
	position: absolute; bottom: 12px; right: 12px;
	background: rgba(0,0,0,0.7); color: white; padding: 5px 10px;
	border-radius: 6px; font-size: 12px; font-weight: 600;
}
.status-badge {
	position: absolute; top: 12px; right: 12px;
	padding: 5px 10px; border-radius: 6px; font-size: 11px; font-weight: 700; color: white;
}
.open { background: #60b246; }
.closed { background: #e23744; }

.card-body { padding: 18px; }
.card-body h3 { font-size: 18px; font-weight: 700; color: #282c3f; margin-bottom: 6px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.row { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
.rating { background: #48c479; color: white; padding: 3px 8px; border-radius: 6px; font-size: 13px; font-weight: 700; }
.cuisine { font-size: 14px; color: #686b78; margin-bottom: 8px; }
.price { font-size: 14px; color: #686b78; }
.address { font-size: 13px; color: #93959f; margin-top: 8px; }

.view-btn {
	margin-top: 12px; width: 100%; padding: 12px; background: #ff2d55;
	color: white; text-align: center; border-radius: 8px; text-decoration: none;
	font-weight: 700; display: block; transition: 0.2s;
}
.view-btn:hover { background: #e02145; }

.no-data { text-align: center; grid-column: 1/-1; padding: 60px; color: #93959f; font-size: 18px; }

/* FOOTER */
footer { background: #000; color: #fff; padding: 40px 6%; text-align: center; margin-top: 50px; }
</style>
</head>
<body>

	<nav class="navbar">
		<div class="logo">Food<span>Verse</span></div>
	<div class="nav-links">
			<a href="#">Home</a> 
			<a href="callRestaurantServlet">Restaurants</a>
			<a href="Cart.jsp">Cart</a>
			<a href="RestaurantProfileServlet">Profile</a> 
			<a href="OrderHistoryServlet">My Orders</a> 
	</div>
	<div class="nav-btns">
			<a href="Login.html" class="login-btn">Login</a> 
			<a href="Register.html" class="signup-btn">Sign Up</a>
	</div>
	</nav>

	<div class="search-wrap">
	<form class="search-box" action="callRestaurantServlet" method="get">
			<input type="text" name="searchQuery" placeholder="Search for restaurant, cuisine or a dish..." />
			<button type="submit">Search</button>
	</form>
	</div>

	<div class="container" id="restaurantList">
	<h2 class="section-title">Top Restaurants Near You</h2>
	<div class="restaurant-grid">
			<%
			List<Restaurant> allRestaurants = (List<Restaurant>) request.getAttribute("allRestaurants");
			String defaultImg = "https://images.unsplash.com/photo-1565299624946-b28f40a0ca4b?w=600";
			if (allRestaurants != null && !allRestaurants.isEmpty()) {
				for (Restaurant restaurant : allRestaurants) {
					String img = restaurant.getImagePath();
					if (img == null || img.trim().isEmpty()) {
						img = defaultImg;
					}
					img = img + "?v=" + System.currentTimeMillis();
			%>
			<div class="restaurant-card">
				<div class="img-wrap">
					<img src="<%=img%>" onerror="this.src='<%=defaultImg%>'" alt="<%=restaurant.getName()%>" /> 
					<span class="badge">50% OFF</span>
					<span class="time-badge">⚡ <%=restaurant.getDeliveryTime()%> mins</span>
					<span class="status-badge <%=restaurant.isActive() ? "open" : "closed"%>">
						<%=restaurant.isActive() ? "OPEN" : "CLOSED"%>
					</span>
				</div>
				<div class="card-body">
					<h3><%=restaurant.getName()%></h3>
					<div class="row">
						<span class="rating">⭐ <%=restaurant.getRating()%></span>
						<span class="price">₹300 for two</span>
					</div>
					<p class="cuisine"><%=restaurant.getCuisineType()%></p>
					<p class="address">📍 <%=restaurant.getAddress()%></p>
					<a href="menu?restaurantID=<%=restaurant.getRestaurantID()%>" class="view-btn">View Menu</a>
				</div>
			</div>
			<%
				}
			} else {
			%>
				<div class="no-data">No Restaurants Found in your area 😔</div>
			<%
			}
			%>
	</div>
	</div>

	<footer>
	<p>© 2025 FoodVerse. Made with ❤️ for Food Lovers</p>
	</footer>
</body>
</html>
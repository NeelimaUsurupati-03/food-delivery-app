<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.List,com.food.Model.Menu,com.food.Model.Restaurant"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title><%=((Restaurant) request.getAttribute("restaurant")).getName()%>
	- FoodVerse</title>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap"
	rel="stylesheet" />

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Poppins", sans-serif;
}

body {
	background: #f8f8f8;
	color: #282c3f;
}

/* GLASS NAVBAR */
.navbar {
	position: sticky;
	top: 0;
	background: rgba(255, 255, 255, 0.85);
	backdrop-filter: blur(16px);
	-webkit-backdrop-filter: blur(16px);
	padding: 14px 6%;
	border-bottom: 1px solid rgba(255, 255, 255, 0.3);
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
	z-index: 100;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.logo {
	font-size: 28px;
	font-weight: 800;
	color: #282c3f;
}

.logo span {
	color: #ff2d55;
	background: linear-gradient(135deg, #ff2d55, #ff6b8a);
	-webkit-background-clip: text;
	-webkit-text-fill-color: transparent;
}

.cart-icon {
	font-size: 14px;
	font-weight: 600;
	color: #282c3f;
	text-decoration: none;
	padding: 8px 16px;
	background: rgba(255, 255, 255, 0.6);
	backdrop-filter: blur(10px);
	border: 1px solid rgba(255, 255, 255, 0.4);
	border-radius: 10px;
	transition: 0.2s;
}

.cart-icon:hover {
	background: rgba(255, 45, 85, 0.9);
	color: #fff;
	border-color: #ff2d55;
}

/* RESTAURANT HEADER */
.restaurant-info {
	padding: 25px 6%;
	background: #fff;
	border-bottom: 1px solid #e9e9e9;
}

.restaurant-info h1 {
	font-size: 28px;
	font-weight: 800;
	margin-bottom: 8px;
}

.restaurant-meta {
	font-size: 14px;
	color: #686b78;
	display: flex;
	gap: 12px;
	align-items: center;
	flex-wrap: wrap;
}

.rating-badge {
	background: #48c479;
	color: white;
	padding: 3px 8px;
	border-radius: 6px;
	font-weight: 700;
	font-size: 12px;
}

/* MENU GRID */
.wrap {
	max-width: 1400px;
	margin: 30px auto 50px;
	padding: 0 6%;
}

.section-heading {
	font-size: 22px;
	font-weight: 700;
	margin-bottom: 20px;
}

.grid {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 20px;
}

/* CARD */
.card {
	background: #ffffff;
	border: 1px solid #e9e9e9;
	border-radius: 12px;
	overflow: hidden;
	transition: 0.2s;
	display: flex;
	flex-direction: column;
}

.card:hover {
	box-shadow: 0 4px 16px rgba(40, 44, 63, 0.1);
	transform: translateY(-2px);
}

.card-img {
	width: 100%;
	height: 160px;
	background: #f0f0f0;
	overflow: hidden;
	border-radius: 12px 12px 0 0;
}

.card-img img {
	width: 100%;
	height: 100%;
	object-fit: cover;
} /* image fit */
.card-content {
	padding: 14px;
	flex: 1;
	display: flex;
	flex-direction: column;
}

.card-tag {
	display: inline-flex;
	width: 16px;
	height: 16px;
	border: 1.5px solid;
	border-radius: 3px;
	align-items: center;
	justify-content: center;
	margin-bottom: 6px;
}

.veg {
	border-color: #0a9d58;
}

.veg-dot {
	width: 8px;
	height: 8px;
	background: #0a9d58;
	border-radius: 50%;
}

.nonveg {
	border-color: #d32f2f;
}

.nonveg-dot {
	width: 8px;
	height: 8px;
	background: #d32f2f;
	border-radius: 50%;
}

.card-name {
	font-size: 15px;
	font-weight: 700;
	margin-bottom: 4px;
	line-height: 1.3;
	height: 38px;
	overflow: hidden;
}

.card-price {
	font-size: 15px;
	font-weight: 600;
	margin-bottom: 8px;
}

.card-desc {
	font-size: 12px;
	color: #686b78;
	line-height: 1.4;
	margin-bottom: 12px;
	flex-grow: 1;
	height: 32px;
	overflow: hidden;
}

.add-btn {
	width: 100%;
	padding: 9px 0;
	background: #fff;
	color: #ff2d55;
	border: 1px solid #ff2d55;
	border-radius: 8px;
	font-weight: 800;
	font-size: 14px;
	cursor: pointer;
	transition: 0.2s;
	text-transform: uppercase;
}

.add-btn:hover {
	background: #ff2d55;
	color: #fff;
	box-shadow: 0 2px 8px rgba(255, 45, 85, 0.3);
}

.empty {
	grid-column: 1/-1;
	text-align: center;
	padding: 80px 20px;
	color: #93959f;
	font-size: 18px;
	font-weight: 600;
}

/* RESPONSIVE */
@media ( max-width : 1200px) {
	.grid {
		grid-template-columns: repeat(3, 1fr);
	}
	@media ( max-width : 900px) {
		.grid {
			grid-template-columns: repeat(2, 1fr);
		}
	}
	@media ( max-width : 600px) {
		.grid {
			grid-template-columns: 1fr;
		}
		.navbar, .restaurant-info, .wrap {
			padding-left: 4%;
			padding-right: 4%;
		}
	}
}
</style>
</head>

<body>
	<%
	Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
	%>

	<div class="navbar">
		<div class="logo">
			Food<span>Verse</span>
		</div>
		<a href="Cart.jsp" class="cart-icon">🛒 Cart</a>
	</div>

	<div class="restaurant-info">
		<h1><%=restaurant.getName()%></h1>
		<div class="restaurant-meta">
			<span class="rating-badge">★ <%=restaurant.getRating()%></span> <span><%=restaurant.getDeliveryTime()%>
				mins</span> <span>•</span> <span><%=restaurant.getCuisineType()%></span>
		</div>
	</div>

	<div class="wrap">
		<h2 class="section-heading">Menu</h2>
		<div class="grid">
			<%
			List<Menu> allMenuByRestaurantID = (List<Menu>) request.getAttribute("allMenuByRestaurantID");
			if (allMenuByRestaurantID != null && !allMenuByRestaurantID.isEmpty()) {
				for (Menu menu : allMenuByRestaurantID) {
			%>

			<div class="card">
				<div class="card-img">
					<%
					String imgPath = menu.getImagePath();
					if (imgPath != null && !imgPath.trim().isEmpty()) {
						// External URL unte direct use
						if (imgPath.startsWith("http")) {
					%>
					<img src="<%=imgPath%>" alt="<%=menu.getItemName()%>"
						referrerpolicy="no-referrer"
						onerror="this.src='https://placehold.co/160x160/ff2d55/ffffff?text=<%=menu.getItemName().charAt(0)%>';">
					<%
					} else {
					// Local path
					if (!imgPath.startsWith("/"))
						imgPath = "/" + imgPath;
					%>
					<img src="<%=request.getContextPath() + imgPath%>"
						alt="<%=menu.getItemName()%>"
						onerror="this.src='https://placehold.co/160x160/ff2d55/ffffff?text=<%=menu.getItemName().charAt(0)%>';">
					<%
					}
					} else {
					String placeholder = "https://placehold.co/160x160/ff2d55/ffffff?text=" + menu.getItemName().charAt(0);
					%>
					<img src="<%=placeholder%>" alt="<%=menu.getItemName()%>">
					<%
					}
					%>
				</div>

				<div class="card-content">
					<div class="card-tag <%=menu.isVeg() ? "veg" : "nonveg"%>">
						<div class="<%=menu.isVeg() ? "veg-dot" : "nonveg-dot"%>"></div>
					</div>
					<div class="card-name"><%=menu.getItemName()%></div>
					<div class="card-price">
						₹<%=menu.getPrice()%></div>
					<p class="card-desc"><%=menu.getDescription()%></p>

					<form action="CartServlet" method="POST">
						<input type="hidden" name="menuId" value="<%=menu.getMenuID()%>">
						<input type="hidden" name="restaurantId"
							value="<%=menu.getRestaurantID()%>"> <input type="hidden"
							name="quantity" value="1"> <input type="hidden"
							name="action" value="add">
						<button type="submit" class="add-btn">ADD</button>
					</form>
				</div>
			</div>

			<% }
		} else { %>
			<div class="empty">No menu items found for this restaurant</div>
			<% } %>
		</div>
	</div>
</body>
</html>
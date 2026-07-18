<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.food.Model.Cart,com.food.Model.CartItem"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>Your Cart - FoodVerse</title>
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
	background: #f8f9fa;
	color: #282c3f;
	padding: 40px 20px;
}

/* CONTAINER */
.container {
	max-width: 1000px;
	margin: auto;
	padding: 30px;
	background: #fff;
	border-radius: 16px;
	border: 1px solid #e9e9e9;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

h2 {
	font-size: 28px;
	font-weight: 800;
	margin-bottom: 5px;
	color: #282c3f;
}

p.subtitle {
	color: #686b78;
	margin-bottom: 25px;
	font-size: 15px;
}

/* CART TABLE */
.cart-table {
	width: 100%;
	border-collapse: collapse;
	margin-bottom: 20px;
}

.cart-table th {
	background: #f8f9fa;
	padding: 14px 12px;
	text-align: left;
	font-weight: 700;
	border-bottom: 2px solid #e9e9e9;
	color: #282c3f;
	font-size: 14px;
}

.cart-table td {
	padding: 18px 12px;
	border-bottom: 1px solid #f0f0f0;
	vertical-align: middle;
}

.item-name {
	font-weight: 600;
	color: #282c3f;
	font-size: 15px;
}

.price, .total {
	color: #ff2d55;
	font-weight: 700;
	font-size: 15px;
}

/* BUTTONS */
.qty-controls {
	display: flex;
	align-items: center;
	gap: 10px;
}

.btn-qty {
	width: 30px;
	height: 30px;
	border-radius: 6px;
	border: 1px solid #ff2d55;
	background: #fff;
	color: #ff2d55;
	font-size: 16px;
	font-weight: 700;
	cursor: pointer;
	transition: 0.2s;
}

.btn-qty:hover {
	background: #ff2d55;
	color: white;
}

.btn-remove {
	padding: 8px 14px;
	border: 1px solid #ff2d55;
	background: transparent;
	color: #ff2d55;
	border-radius: 6px;
	cursor: pointer;
	font-weight: 600;
	font-size: 14px;
	transition: 0.2s;
}

.btn-remove:hover {
	background: #ff2d55;
	color: white;
}

/* SUMMARY */
.summary {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-top: 25px;
	padding: 20px;
	background: #f8f9fa;
	border-radius: 12px;
	border: 1px solid #e9e9e9;
	flex-wrap: wrap;
	gap: 15px;
}

.btn-add {
	padding: 12px 20px;
	border: 1.5px solid #ff2d55;
	background: #fff;
	color: #ff2d55;
	border-radius: 8px;
	text-decoration: none;
	font-weight: 700;
	transition: 0.2s;
}

.btn-add:hover {
	background: #ff2d55;
	color: white;
}

.grand-total {
	font-size: 22px;
	font-weight: 800;
	color: #282c3f;
}

.grand-total span {
	color: #ff2d55;
}

.btn-checkout {
	padding: 12px 28px;
	background: #ff2d55;
	color: white;
	border: none;
	border-radius: 8px;
	text-decoration: none;
	font-weight: 700;
	font-size: 15px;
	transition: 0.2s;
}

.btn-checkout:hover {
	background: #e02145;
	transform: translateY(-2px);
}

/* EMPTY CART */
.empty-cart {
	text-align: center;
	padding: 60px 20px;
	background: #fff;
	border: 1px solid #e9e9e9;
	border-radius: 16px;
}

.empty-cart h2 {
	margin-bottom: 20px;
	font-size: 24px;
	color: #282c3f;
}
</style>
</head>
<body>

	<div class="container">
		<h2>Your Cart</h2>
		<p class="subtitle">Review your selected food items</p>

		<%
		Cart cart = (Cart) session.getAttribute("cart");
		Integer restaurantId = (Integer) session.getAttribute("restaurantId");
		int grandTotal = 0;
		if (cart != null && !cart.getItems().isEmpty()) {
			for (CartItem gtItem : cart.getItems().values()) {
				grandTotal += gtItem.getTotalPrice();
			}
		}
		%>

		<%
		if (cart != null && !cart.getItems().isEmpty()) {
		%>
		<table class="cart-table">
			<tr>
				<th>Item</th>
				<th>Price</th>
				<th>Quantity</th>
				<th>Total</th>
				<th>Action</th>
			</tr>
			<%
			for (CartItem item : cart.getItems().values()) {
			%>
			<tr>
				<td class="item-name"><%=item.getName()%></td>
				<td class="price">₹<%=item.getPrice()%></td>
				<td>
					<div class="qty-controls">
						<form action="CartServlet" method="post" style="display: inline;">
							<input type="hidden" name="menuId" value="<%=item.getMeniId()%>">
							<input type="hidden" name="restaurantId"
								value="<%=restaurantId%>"> <input type="hidden"
								name="action"
								value="<%=item.getQuantity() - 1 <= 0 ? "delete" : "update"%>">
							<input type="hidden" name="quantity"
								value="<%=item.getQuantity() - 1%>">
							<button class="btn-qty" type="submit">-</button>
						</form>
						<%=item.getQuantity()%>
						<form action="CartServlet" method="post" style="display: inline;">
							<input type="hidden" name="menuId" value="<%=item.getMeniId()%>">
							<input type="hidden" name="restaurantId"
								value="<%=restaurantId%>"> <input type="hidden"
								name="action" value="update"> <input type="hidden"
								name="quantity" value="<%=item.getQuantity() + 1%>">
							<button class="btn-qty" type="submit">+</button>
						</form>
					</div>
				</td>
				<td class="total">₹<%=item.getTotalPrice()%></td>
				<td>
					<form action="CartServlet" method="post">
						<input type="hidden" name="menuId" value="<%=item.getMeniId()%>">
						<input type="hidden" name="restaurantId" value="<%=restaurantId%>">
						<input type="hidden" name="action" value="delete">
						<button class="btn-remove" type="submit">Remove</button>
					</form>
				</td>
			</tr>
			<%
			}
			%>
		</table>

		<div class="summary">
			<a class="btn-add" href="menu?restaurantID=<%=restaurantId%>">+
				Add More Items</a>
			<div class="grand-total">
				Grand Total: <span>₹<%=grandTotal%></span>
			</div>
			<a class="btn-checkout" href="checkout.jsp">Proceed to Checkout</a>
		</div>

		<% } else { %>
		<div class="empty-cart">
			<h2>Your Cart is Empty</h2>
			<a class="btn-checkout" href="callRestaurantServlet">Browse
				Restaurants</a>
		</div>
		<% } %>

	</div>

</body>
</html>
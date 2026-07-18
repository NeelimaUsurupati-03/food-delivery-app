<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.food.Model.Cart,com.food.Model.CartItem"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Checkout - FoodVerse</title>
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
	background: #f8f8f8; /* light gray bg like swiggy */
	color: #1a1a1a;
}

/* MAIN WRAPPER */
.checkout-wrapper {
	width: 85%;
	max-width: 1200px;
	margin: 40px auto;
	display: grid;
	grid-template-columns: 1.6fr 1fr; /* delivery bigger */
	gap: 25px;
}

/* CARDS */
.checkout-box, .summary-box {
	background: #fff;
	padding: 28px;
	border-radius: 12px;
	border: 1px solid #e9e9eb;
	box-shadow: 0 2px 8px rgba(40, 44, 63, 0.05);
	transition: box-shadow 0.3s;
}

.checkout-box:hover, .summary-box:hover {
	box-shadow: 0 4px 16px rgba(40, 44, 63, 0.1);
}

.section-title {
	font-size: 20px;
	font-weight: 700;
	margin-bottom: 20px;
	color: #282c3f;
	display: flex;
	align-items: center;
	gap: 10px;
}

.section-title::before {
	content: "";
	width: 4px;
	height: 20px;
	background: #ff2d55;
	border-radius: 2px;
}

/* FORM */
.form-group {
	margin-bottom: 20px;
}

label {
	display: block;
	color: #282c3f;
	margin-bottom: 8px;
	font-size: 14px;
	font-weight: 600;
}

input, textarea, select {
	width: 100%;
	padding: 14px 16px;
	background: #fff;
	border: 1px solid #d4d5d9;
	border-radius: 8px;
	color: #282c3f;
	outline: none;
	font-size: 14px;
	font-weight: 500;
	transition: all 0.2s;
}

input:focus, textarea:focus, select:focus {
	border-color: #ff2d55;
	box-shadow: 0 0 0 2px rgba(255, 45, 85, 0.1);
}

textarea {
	resize: vertical;
	min-height: 80px;
}

/* ORDER SUMMARY */
.summary-item {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 14px 0;
	border-bottom: 1px dashed #e9e9eb;
}

.item-name {
	color: #282c3f;
	font-weight: 600;
	font-size: 15px;
	flex: 1;
}

.item-qty {
	color: #686b78;
	font-size: 14px;
	margin: 0 10px;
}

.item-total {
	color: #ff2d55;
	font-weight: 700;
	font-size: 15px;
}

/* BILL */
.bill-details {
	margin-top: 20px;
}

.bill-row {
	display: flex;
	justify-content: space-between;
	padding: 10px 0;
	color: #686b78;
	font-size: 14px;
}

.grand-total-row {
	display: flex;
	justify-content: space-between;
	padding: 16px 0;
	font-size: 18px;
	font-weight: 800;
	border-top: 1px solid #e9e9eb;
	margin-top: 8px;
	color: #282c3f;
}

.grand-total-row span:last-child {
	color: #ff2d55;
	font-size: 20px;
}

/* BUTTONS */
.place-order {
	width: 100%;
	padding: 16px;
	margin-top: 20px;
	background: #ff2d55;
	border: none;
	color: white;
	border-radius: 8px;
	cursor: pointer;
	font-size: 16px;
	font-weight: 700;
	letter-spacing: 0.5px;
	text-transform: uppercase;
	transition: 0.2s;
}

.place-order:hover {
	background: #e02145;
	transform: translateY(-1px);
	box-shadow: 0 4px 12px rgba(255, 45, 85, 0.3);
}

.place-order:active {
	transform: translateY(0);
}

.back-cart-btn {
	width: 100%;
	padding: 14px;
	margin-top: 12px;
	background: #fff;
	border: 1px solid #d4d5d9;
	color: #282c3f;
	border-radius: 8px;
	cursor: pointer;
	font-size: 15px;
	font-weight: 600;
	text-align: center;
	text-decoration: none;
	display: block;
	transition: 0.2s;
}

.back-cart-btn:hover {
	border-color: #ff2d55;
	color: #ff2d55;
}

/* EMPTY CART */
.empty {
	text-align: center;
	padding: 100px 20px;
}

.empty h2 {
	font-size: 28px;
	color: #282c3f;
	margin-bottom: 12px;
	font-weight: 700;
}

.empty p {
	color: #686b78;
	margin-bottom: 25px;
	font-size: 16px;
}

.empty .back {
	padding: 14px 32px;
	background: #ff2d55;
	color: white;
	border-radius: 8px;
	text-decoration: none;
	font-weight: 700;
	display: inline-block;
	transition: 0.2s;
}

.empty .back:hover {
	background: #e02145;
	transform: translateY(-1px);
}

/* RESPONSIVE */
@media ( max-width : 900px) {
	.checkout-wrapper {
		grid-template-columns: 1fr;
		width: 92%;
		margin: 20px auto;
	}
	.checkout-box, .summary-box {
		padding: 20px;
	}
}
</style>
</head>
<body>

	<%
	Cart cart = (Cart) session.getAttribute("cart");
	Integer restaurantId = (Integer) session.getAttribute("restaurantId");

	int grandTotal = 0;
	double deliveryFee = 40;
	double platformFee = 5;

	if (cart != null && !cart.getItems().isEmpty()) {

		for (CartItem item : cart.getItems().values()) {
			grandTotal = grandTotal + item.getTotalPrice();
		}
		double finalAmount = grandTotal + deliveryFee + platformFee;
	%>
	<form action="checkout" method="post">
		<div class="checkout-wrapper">
			<div class="checkout-box">
				<h2 class="section-title">Delivery Details</h2>
				<div class="form-group">
					<label>Full Name</label> <input type="text" name="customerName"
						placeholder="John Doe" required>
				</div>
				<div class="form-group">
					<label>Mobile Number</label> <input type="tel" name="mobileNumber"
						placeholder="+91 9876543210" required>
				</div>
				<div class="form-group">
					<label>Delivery Address</label>
					<textarea name="address" placeholder="House no, Street, Area, City"
						required></textarea>
				</div>

				<div class="form-group">
					<label>Payment Method</label> <select name="paymentMode" required>
						<option value="">Select Payment Method</option>
						<option value="Cash On Delivery">💵 Cash On Delivery</option>
						<option value="UPI">📱 UPI</option>
						<option value="Debit Card">💳 Debit Card</option>
						<option value="Credit Card">💳 Credit Card</option>
						<option value="Net Banking">🏦 Net Banking</option>
					</select>
				</div>

				<input type="hidden" name="restaurantID" value="<%=restaurantId%>">
				<input type="hidden" name="totalAmount" value="<%=finalAmount%>">

			</div>
			<div class="summary-box">
				<h2 class="section-title">Order Summary</h2>

				<%
				for (CartItem item : cart.getItems().values()) {
				%>
				<div class="summary-item">
					<div class="item-name"><%=item.getName()%></div>
					<div class="item-qty">
						x<%=item.getQuantity()%></div>
					<div class="item-total">
						₹<%=item.getTotalPrice()%></div>
				</div>
				<%
				}
				%>

				<div class="bill-details">
					<div class="bill-row">
						<span>Item Total</span> <span>₹<%=grandTotal%></span>
					</div>
					<div class="bill-row">
						<span>Delivery Fee</span> <span>₹<%=deliveryFee%></span>
					</div>
					<div class="bill-row">
						<span>Platform Fee</span> <span>₹<%=platformFee%></span>
					</div>
					<div class="grand-total-row">
						<span>To Pay</span> <span>₹<%=finalAmount%></span>
					</div>
				</div>
				<%
				session.setAttribute("finalAmount", finalAmount);
				%>

				<button type="submit" class="place-order">Place Order</button>
				<a href="Cart.jsp" class="back-cart-btn">← Back to Cart</a>
			</div>
		</div>
	</form>
	<%
	} else {
	%>
	<div class="empty">
		<h2>Your Cart is Empty</h2>
		<p>Add items to get started with your order</p>
		<a class="back" href="callRestaurantServlet">Browse Restaurants</a>
	</div>
	<%
}
%>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.food.Model.OrderTable"%>

<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Order Confirmed - FoodVerse</title>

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
	background: #ffffff;
	color: #1a1a1a;
}

/* MAIN SECTION - Centered */
.order-section {
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	padding: 50px 6%;
	background: linear-gradient(180deg, #fff 0%, #fafafa 100%);
}

/* ORDER CARD - matches restaurant card style */
.order-card {
	width: 420px;
	background: #fff;
	border-radius: 16px;
	padding: 32px 28px;
	text-align: center;
	border: 1px solid #f0f0f0;
	box-shadow: 0 15px 30px rgba(0, 0, 0, 0.08);
	animation: slideUp 0.5s ease;
}

@
keyframes slideUp {from { opacity:0;
	transform: translateY(20px);
}

to {
	opacity: 1;
	transform: translateY(0);
}

}

/* TICK ICON */
.tick {
	width: 80px;
	height: 80px;
	margin: 0 auto 20px;
	background: linear-gradient(135deg, #60b246, #48c479);
	border-radius: 50%;
	display: flex;
	justify-content: center;
	align-items: center;
	font-size: 40px;
	color: white;
	box-shadow: 0 8px 20px rgba(96, 178, 70, 0.3);
	animation: pop 0.5s ease 0.2s both;
}

@
keyframes pop { 0% {
	transform: scale(0);
}

50
%
{
transform
:
scale(
1.1
);
}
100
%
{
transform
:
scale(
1
);
}
}
.order-card h1 {
	color: #60b246;
	margin-bottom: 8px;
	font-size: 24px;
	font-weight: 700;
}

.subtitle {
	color: #686b78;
	margin-bottom: 20px;
	font-size: 14px;
}

/* DETAILS BOX */
.details {
	background: #f8f8f8;
	padding: 18px;
	border-radius: 12px;
	text-align: left;
	margin-bottom: 20px;
	border: 1px solid #f0f0f0;
}

.details p {
	margin: 10px 0;
	font-size: 14px;
	color: #282c3f;
	display: flex;
	justify-content: space-between;
	align-items: center;
	font-weight: 500;
}

.details span {
	font-weight: 700;
	color: #1a1a1a;
}

/* BUTTON - same as restaurant view-btn */
.btn {
	display: inline-block;
	text-decoration: none;
	width: 100%;
	padding: 14px 28px;
	background: #ff2d55;
	color: white;
	border-radius: 8px;
	font-weight: 700;
	font-size: 16px;
	transition: 0.2s;
	border: none;
	cursor: pointer;
}

.btn:hover {
	background: #e02145;
	transform: translateY(-2px);
}

/* FOOTER - same as restaurant.jsp */
footer {
	background: #000;
	color: #fff;
	padding: 40px 6%;
	text-align: center;
}

/* MOBILE */
@media ( max-width : 500px) {
	.order-card {
		width: 100%;
		padding: 28px 20px;
	}
	.tick {
		width: 70px;
		height: 70px;
		font-size: 35px;
	}
	h1 {
		font-size: 20px;
	}
}
</style>
</head>
<body>

	<div class="order-section">
		<div class="order-card">
			<div class="tick">✓</div>
			<h1>Order Placed Successfully!</h1>
			<p class="subtitle">Thank you for ordering with FoodVerse.</p>

			<%
            OrderTable order = (OrderTable) session.getAttribute("order");
            if(order != null){
            %>
			<div class="details">
				<p>
					Order ID <span>#<%=order.getOrderID()%></span>
				</p>
				<p>
					Payment Mode <span><%=order.getPaymentMethod()%></span>
				</p>
				<p>
					Status <span><%=order.getStatus()%></span>
				</p>
				<p>
					Order Date <span><%=order.getOrderDate()%></span>
				</p>
				<p>
					Total Amount <span>₹ <%=order.getTotalAmount()%></span>
				</p>
			</div>
			<%
            } else {
            %>
			<div class="details">
				<p style="justify-content: center; color: #e23744;">Order
					details not found</p>
			</div>
			<%
            }
            %>

			<a href="callRestaurantServlet" class="btn">Continue Shopping</a>
		</div>
	</div>

	<footer>
		<p>© 2025 FoodVerse. Made with ❤️ for Food Lovers</p>
	</footer>
</body>
</html>
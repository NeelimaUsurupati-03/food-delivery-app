# 🍔 Food Delivery App - Java Full Stack

Java Full Stack Food Delivery Web Application using Servlets, JSP, JDBC & MySQL.

## 🚀 Features
- User Registration & Login with Session Management
- Restaurant Menu Browsing with Categories
- Cart Management - Add/Remove Items
- Order Placement & Order History
- Admin Panel for Menu & Order Management
- Responsive UI with JSP & CSS

## 🛠️ Tech Stack
- **Backend:** Java, Servlets, JSP
- **Frontend:** HTML, CSS, JavaScript, JSP
- **Database:** MySQL, JDBC
- **Server:** Apache Tomcat 9+
- **Tools:** Eclipse/IntelliJ, Git

## 📁 Project Structure
src/main/
├── java/com/foodapp/
│   ├── dao/         - Database operations
│   ├── model/       - User, Menu, Cart, Order models
│   ├── servlets/    - Login, Menu, Cart, Order servlets
│   └── util/        - DB Connection utility
└── webapp/
    ├── jsp/         - Login, Menu, Cart, Order pages
    ├── css/         - Styling
    └── WEB-INF/     - web.xml

## ⚙️ How to Run
1. Clone: `git clone https://github.com/NeelimaUsurupati-03/food-delivery-app`
2. Create MySQL DB `food_delivery_db` & import `database.sql`
3. Update DB credentials in `DBConnection.java`
4. Deploy on Tomcat server
5. Open: `http://localhost:8080/food-delivery-app`

## 🔑 Demo Login
- User: Register new account
- Admin: admin / admin123 (if configured)

## 🔗 Links
- GitHub: https://github.com/NeelimaUsurupati-03/food-delivery-app
- Tech: Java Full Stack

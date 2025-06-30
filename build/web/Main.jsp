<%--
    Document   : User
    Created on : Jul 23, 2023, 11:00:00 AM
    Author     : Global
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <header>
        <h1>Store Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Admin</a>
        </div>
        <div class="logout">
        <a href="AdminLogin.jsp">Logout</a> 
        </div>
    </header>
    <main>
    <h1>Welcome to the Dashboard</h1>
    <div class="options">
        <a href="Users.jsp" class="option">
            <img src="Pictures/profile_icon.png" alt="Users Management">
            <h2>Users Management</h2>
            <p>Manage and view user information. Add, edit, and delete user records.</p>
        </a>
        <a href="Products.jsp" class="option">
            <img src="Pictures/product.png" alt="Products Management">
            <h2>Products Management</h2>
            <p>Manage your product inventory. Add, update, and delete product details.</p>
        </a>
        <a href="Purchases.jsp" class="option">
            <img src="Pictures/purchases.png" alt="Purchases Management">
            <h2>Purchases Management</h2>
            <p>Track and manage product purchases. Keep records of purchases and sales.</p>
        </a>
        <a href="Report.jsp" class="option">
            <img src="Pictures/reports.png" alt="View Report">
            <h2>View Report</h2>
            <p>View detailed reports and analaytics related to user activity and product sales.</p>
        </a>
    </div>
    </main>
</body>
</html>

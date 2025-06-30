<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.Purchase" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Purchase</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <header>
        <h1>Purchases Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Admin</a>
        </div>
    </header>
    <main>
        <div class="container">
            <section class="add-purchase">
                <h2>Update Purchase</h2>
                <form action="processUpdatePurchaseServlet" method="post">
                     <label for="cnic">ID:</label>
                     <input type="text" id="purchaseId" name="purchaseId" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getId() : "" %>" readonly>

                    <label for="cnic">CNIC:</label>
                    <input type="text" id="cnic" name="cnic" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getCnic() : "" %>">

                    <label for="name">Name:</label>
                    <input type="text" id="name" name="name" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getPersonName() : "" %>">

                    <label for="address">Address:</label>
                    <input type="text" id="address" name="address" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getAddress() : "" %>">

                    <label for="productName">Product Name:</label>
                    <input type="text" id="productName" name="productName" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getProductName() : "" %>">

                    <label for="quantity">Quantity:</label>
                    <input type="number" id="quantity" name="quantity" required value="<%= (request.getAttribute("purchase") != null) ? ((Purchase) request.getAttribute("purchase")).getQuantity() : "" %>">
                    
                    <label for="amount">Amount:</label>
                    <input type="number" id="amount" name="amount" required>
                    
                    <div class="buttons">
                        <input type="submit" value="Update Purchase">
                        <input type="reset" value="Reset">
                    </div>
                </form>
            </section>
        </div>
    </main>
</body>
</html>

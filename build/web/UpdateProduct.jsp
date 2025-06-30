<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.Product" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Management - Update Product</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <header>
        <h1>Product Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Admin</a>
        </div>
    </header>
    <main>
        <div class="container">
            <section class="add-product">
                <h2>Update Product</h2>
                <form action="processUpdateProductServlet" method="post">
                    <label for="productId">Product ID:</label>
                    <input type="text" id="productId" name="productId" required value="<%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getId() : "" %>" readonly>

                    <label for="productName">Product Name:</label>
                    <input type="text" id="productName" name="productName" required value="<%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getName() : "" %>">

                    <label for="productPrice">Product Price:</label>
                    <input type="number" id="productPrice" name="productPrice" required value="<%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getPrice() : "" %>">

                    <label for="productDescription">Product Description:</label>
                    <textarea id="productDescription" name="productDescription" required><%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getDescription() : "" %></textarea>

                    <label for="productCategory">Product Category:</label>
                    <input type="text" id="productCategory" name="productCategory" required value="<%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getCategory() : "" %>">

                    <label for="productStock">Product Stock:</label>
                    <input type="number" id="productStock" name="productStock" required value="<%= (request.getAttribute("product") != null) ? ((Product) request.getAttribute("product")).getStock() : "" %>">

                    <div class="buttons">
                        <input type="submit" value="Update Product">
                        <input type="reset" value="Reset">
                    </div>
                </form>
            </section>
        </div>
    </main>
</body>
</html>

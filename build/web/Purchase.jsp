<%-- 
    Document   : Purchases
    Created on : Jul 23, 2023, 10:30:00 AM
    Author     : Global
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Backend.Product"%>
<%@page import="Backend.ProductDAM"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
    <title>Purchases Management</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
    
</head>
<body>
    <header>
        <h1>Store Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Update Profile</a>
        </div>
    </header>
    <main>
        <div class="container">
            <section class="add-purchase">
       
                <h2>Purchase Product</h2>
                <form action="PurchaseServlet" method="post">
                <label for="cnic">CNIC:</label>
                <input type="text" id="cnic" name="cnic" required>

                <label for="name">Name:</label>
                <input type="text" id="name" name="name" required>

                <label for="address">Address:</label>
                <input type="text" id="address" name="address" required>
                          <% 
              // Retrieve the productId from the query parameter
              String productIdString = request.getParameter("productId");
              if (productIdString != null && !productIdString.isEmpty()) {
                try {
                // Convert the productId from String to int (assuming productId is an int)
                int productId = Integer.parseInt(productIdString);
                
                // Now you have the productId, and you can use it to display the product details or perform any other actions.

                // Example: Fetch the product details
                ProductDAM productManager = new ProductDAM();
                Product product = productManager.searchProduct(productId);
                String productName = product.getName();
                 double productPrice = product.getPrice();
                %>
                <label for="productName">Product Name:</label>
                <input type="text" id="productName" name="productName" value="<%= productName %>" readonly>
                 <input type="hidden" id="price" name="price" value="<%= productPrice %>">
                
               <% 
                } catch (NumberFormatException e) {
                    // Handle if the productId is not a valid integer
                    // Show an error message as a popup using JavaScript
               %>
            <script>
                alert("Error: Invalid product ID");
            // Redirect back to the previous page (optional)
            window.history.back();
            </script>
            <% 
                }
            } else {
                // Handle if the productId parameter is missing or empty
                // Show an error message as a popup using JavaScript
             %>
           <script>
            alert("Error: Product ID not provided");
            // Redirect back to the previous page (optional)
            window.history.back();
        </script>
        <% 
            }
        %>
       
                <label for="quantity">Quantity:</label>
                <input type="number" id="quantity" name="quantity" required>

                    <div class="buttons">
                        <input type="submit" value="Submit">
                        <input type="reset" value="Reset">
                    </div>
                </form>
            </section>
        </div>
    </main>
</body>
</html>

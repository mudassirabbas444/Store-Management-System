<%-- 
    Document   : Main
    Created on : Jul 23, 2023, 10:15:55 AM
    Author     : Global
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Backend.Product"%>
<%@page import="Backend.ProductDAM"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
    <title>Product Management</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
    
</head>
<body>
    <header>
        <h1>Product Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile bgv  Icon">
            <a href="UpdateProfile.jsp">Admin</a>
        </div>
     
    </header>
    <main>
         <div class="container">
              <%-- Add this at the beginning of your "Products.jsp" page --%>

        <section class="add-product">
                <h2>Add Product</h2>
                <!-- ... rest of the "Add Product" form ... -->
                 <form action="addProductServlet" method="post">
                <label for="productName">Product Name:</label>
                <input type="text" id="productName" name="productName" required>

                <label for="productPrice">Product Price:</label>
                <input type="number" id="productPrice" name="productPrice" required>

                <label for="productDescription">Product Description:</label>
                <textarea id="productDescription" name="productDescription" required></textarea>

                <label for="productCategory">Product Category:</label>
                <input type="text" id="productCategory" name="productCategory" required>

                <label for="productStock">Product Stock:</label>
                <input type="number" id="productStock" name="productStock" required>

                <div class="buttons">
                    <input type="submit" value="Add Product">
                    <input type="reset" value="Reset">
                </div>
            </form>
            </section>
            <section class="right-section">
               <section class="search-product">
                 <h2>Search Product</h2>
                 <input type="text" id="searchInput" placeholder="Search Product">
        <!-- Use JavaScript to handle the search functionality -->
                    <button id="searchButton" onclick="searchProduct()">Search</button>
            </section>

    <section class="product-list">
       <h2>Available Products</h2>

    <!-- Retrieve the list of products or search results from the request attribute -->
    <%
        List<Product> products;
        if (request.getAttribute("searchResults") != null) {
            products = (List<Product>) request.getAttribute("searchResults");
        } else {
            // If no search results, display all products
            ProductDAM productDAM = new ProductDAM();
            products = productDAM.getProducts();
        }
    %>

    <%-- Loop through the products and display their information --%>
    <% for (Product product : products) { %>
            <div class="product">
                <h3><%= product.getName() %></h3>
                <img src="Pictures/product.png" alt="Profile Icon">
                <p>Price: <%= product.getPrice() %></p>
                <p>Description: <%= product.getDescription() %></p>
                <p>Category: <%= product.getCategory() %></p>
                <p>Stock: <%= product.getStock() %></p>
               <div class="buttons">
                                <form action="UpdateProductServlet" method="post">
                                    <input type="hidden" name="id" value="<%= product.getId() %>">
                                    <button type="submit" class="update-button">Update</button>
                                </form>
                                <form action="DeleteProductServlet" method="post">
                                    <input type="hidden" name="id" value="<%=product.getId() %>">
                                    <button type="submit" class="delete-button">Delete</button>
                                </form>
                            </div>
            </div>
        <% } %>
</section>

<!-- Add a script to handle the search functionality -->
<script>
    function searchProduct() {
        var searchQuery = document.getElementById("searchInput").value;
        // Send the search query to the SearchProductServlet
        window.location.href = "SearchProductServlet1?searchQuery=" + encodeURIComponent(searchQuery);
    }
</script>

        </section>
         </div>
    </main>
</body>
</html>
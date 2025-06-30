<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.Purchase" %>
<%@ page import="Backend.PurchaseDAM" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <title>Purchases Management</title>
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
            <h2>Add Purchase</h2>
            <form action="addPurchaseServlet" method="post">
                <label for="cnic">CNIC:</label>
                <input type="text" id="cnic" name="cnic" required>

                <label for="name">Name:</label>
                <input type="text" id="name" name="name" required>

                <label for="address">Address:</label>
                <input type="text" id="address" name="address" required>

                <label for="productName">Product Name:</label>
                <input type="text" id="productName" name="productName" required>

                <label for="quantity">Quantity:</label>
                <input type="number" id="quantity" name="quantity" required>
                
                <label for="amount">Amount:</label>
                <input type="number" id="amount" name="amount" required>

 
                <div class="buttons">
                    <input type="submit" value="Add Purchase">
                    <input type="reset" value="Reset">
                </div>
            </form>
        </section>


            <section class="right-section">
                <section class="search-purchase">
                    <h2>Search Purchase</h2>
                    <input type="text" id="searchInput" placeholder="Search Purchase">
                    <!-- Use JavaScript to handle the search functionality -->
                    <button id="searchButton" onclick="searchPurchase()">Search</button>
                </section>

                <section class="purchase-list">
                    <h2>Recent Purchases</h2>

                    <!-- Retrieve the list of purchases or search results from the request attribute -->
                    <%
                        List<Purchase> purchaseList;
                        if (request.getAttribute("searchResults") != null) {
                            purchaseList = (List<Purchase>) request.getAttribute("searchResults");
                        } else {
                            // If no search results, display recent purchases
                            PurchaseDAM purchaseDAM = new PurchaseDAM();
                            purchaseList = purchaseDAM.getPurchases();
                         
                        }
                    %>

                    <%-- Loop through the list of purchases and generate the HTML --%>
                    <% for (Purchase purchase : purchaseList) { %>
                        <div class="purchase">
                            <h3><%= "Purchase: " + purchase.getId() %></h3>
                            <p>CNIC: <%= purchase.getCnic() %></p>
                            <p>Name: <%= purchase.getPersonName() %></p>
                            <p>Address: <%= purchase.getAddress() %></p>
                            <p>Product: <%= purchase.getProductName() %></p>
                            <p>Quantity: <%= purchase.getQuantity() %></p>
                            <p>Amount: <%= purchase.getAmount() %></p>
                            <div class="buttons">
                                <form action="UpdatePurchaseServlet" method="post">
                                    <input type="hidden" name="id" value="<%= purchase.getId() %>">
                                    <button type="submit" class="update-button">Update</button>
                                </form>
                                <form action="DeletePurchaseServlet" method="post">
                                    <input type="hidden" name="id" value="<%= purchase.getId() %>">
                                    <button type="submit" class="delete-button">Delete</button>
                                </form>
                            </div>
                        </div>
                    <% } %>
                </section>
            </section>
        </div>
    </main>

    <!-- Add a script to handle the search functionality -->
    <script>
        function searchPurchase() {
            var searchQuery = document.getElementById("searchInput").value;
            // Send the search query to the SearchPurchaseServlet
            window.location.href = "SearchPurchaseServlet?searchQuery=" + encodeURIComponent(searchQuery);
        }
    </script>
</body>
</html>

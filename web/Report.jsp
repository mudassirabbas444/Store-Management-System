<%-- 
    Document   : PurchaseReport
    Created on : Jul 23, 2023, 12:00:00 PM
    Author     : Global
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.Purchase" %>
<%@ page import="Backend.PurchaseDAM" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Purchase Report</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <header>
        <h1>Purchase Report</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Admin</a>
        </div>
    </header>
    <main>
        <div class="container">
            <section class="purchase-report">
                <h2>Purchase Summary</h2>
                <table>
                    <thead>
                        <tr>
                            <th>Product Name</th>
                            <th>Quantity</th>
                            <th>Person Name</th>
                            <th>Total Amount</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                             PurchaseDAM purchaseDAM = new PurchaseDAM();
                             List<Purchase> purchases= purchaseDAM.getPurchases();
                            // Assuming getPurchases() returns a List<Purchase> containing purchase data
                            for (Purchase purchase : purchases) {
                        %>
                        <tr>
                            <td><%= purchase.getProductName() %></td>
                            <td><%= purchase.getQuantity() %></td>
                            <td><%= purchase.getPersonName() %></td>
                            <td><%= purchase.getAmount() %></td>
                        </tr>
                        <% 
                            }
                        %>
                    </tbody>
                </table>
            </section>
        </div>
    </main>
</body>
</html>

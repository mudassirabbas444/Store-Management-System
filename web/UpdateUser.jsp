<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management - Update User</title>
    <link rel="stylesheet" type="text/css" href="CSS/User.css">
      <link rel="stylesheet" type="text/css" href="CSS/style.css">

</head>
<body>
    <header>
        <h1>User Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Admin</a>
        </div>
    </header>
    <main>
        <div class="container">
            <section class="add-user">
                <h2>Update User</h2>
                <form action="processUpdateUserServlet" method="post">
                    <label for="cnic">ID:</label>
                    <input type="text" id="cnic" name="cnic" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getCnic() : "" %>" readOnly>

                    <label for="fullName">Full Name:</label>
                    <input type="text" id="fullName" name="fullName" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getFullName() : "" %>">

                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getUsername() : "" %>" >

                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getPassword() : "" %>">

                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getEmail() : "" %>">

                    <label for="dob">Date of Birth:</label>
                    <input type="date" id="dob" name="dob" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getDob() : "" %>">

                    <label for="country">Country:</label>
                    <input type="text" id="country" name="country" required value="<%= (request.getAttribute("user") != null) ? ((User) request.getAttribute("user")).getCountry() : "" %>">

                    <div class="buttons">
                        <input type="submit" value="Update User">
                        <input type="reset" value="Reset">
                    </div>
                </form>
            </section>
        </div>
    </main>
</body>
</html>

<%-- 
    Document   : User
    Created on : Jul 23, 2023, 11:00:00 AM
    Author     : Global
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Backend.User"%> 
<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
     <link rel="stylesheet" type="text/css" href="CSS/User.css">
</head>
<body>
    <header>
        <h1>User Management System</h1>
        <div class="profile">
            <img src="Pictures/profile_icon.png" alt="Profile Icon">
            <a href="#">Update Profile</a>
        </div>
    </header>
<main>
        <div class="container">
            <section class="add-user">
                <h2>Update Profile</h2>
                <form action="ProcessUpdateProfileServlet" method="post">
                    <%-- Retrieve the user object from the session --%>
                    <% HttpSession session1= request.getSession();
                       User user = (User) session1.getAttribute("user");
                    %>
                    
                    <%-- Set the user object properties into the form fields --%>
                      <label for="cnic">CNIC:</label>
                    <input type="text" id="cnic" name="cnic" value="<%= user.getCnic() %>" required>

                    <label for="fullName">Full Name:</label>
                    <input type="text" id="fullName" name="fullName" value="<%= user.getFullName() %>" required>

                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" value="<%= user.getUsername() %>" required>
                    
                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" value="<%= user.getEmail() %>" required>

                    <label for="dob">Date of Birth:</label>
                    <input type="date" id="dob" name="dob" value="<%= user.getDob() %>" required>

                    <label for="country">Country:</label>
                    <input type="text" id="country" name="country" value="<%= user.getCountry() %>" required>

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
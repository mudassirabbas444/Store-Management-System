<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="Backend.User" %>
<%@ page import="Backend.UserDAM" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management - Search User</title>
    <link rel="stylesheet" type="text/css" href="CSS/User.css">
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
                <h2>Add User</h2>
                <form action="addUserServlet" method="post">
                     <label for="ID">ID:</label>
                    <input type="text" id="cnic" name="cnic" required>
                    
                    <label for="fullName">Full Name:</label>
                    <input type="text" id="fullName" name="fullName" required>

                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" required>

                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" required>

                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" required>

                    <label for="dob">Date of Birth:</label>
                    <input type="date" id="dob" name="dob" required>

                    <label for="country">Country:</label>
                    <input type="text" id="country" name="country" required>

                    <div class="buttons">
                        <input type="submit" value="Add User">
                        <input type="reset" value="Reset">
                    </div>
                </form>
            </section>
            <section class="right-section">
                <section class="search-user">
                    <h2>Search User</h2>
                    <input type="text" id="searchInput" placeholder="Search User">
                    <!-- Use JavaScript to handle the search functionality -->
                    <button id="searchButton" onclick="searchUser()">Search</button>
                </section>

                <section class="user-list">
                    <h2>User List</h2>

    <!-- Retrieve the list of users or search results from the request attribute -->
    <%
        List<User> userList = new ArrayList<>(); 
        if (request.getAttribute("searchResults") != null) {
            List<User> searchResults = (List<User>) request.getAttribute("searchResults");
            if (!searchResults.isEmpty()) {
                User user = searchResults.get(0); // Get the first user from the search results list
                userList.add(user);
            }
        } else {
            // If no search results, display all users
            UserDAM userDAM = new UserDAM();
            userList = userDAM.getUsers();
        }
    %>


                    <%-- Loop through the list of users and generate the HTML --%>
                    <% for (User user : userList) { %>
                        <div class="user">
                            <h3><%= "User " + user.getUsername() %></h3>
                            <p>ID: <%= user.getCnic() %></p>
                            <p>Full Name: <%= user.getFullName() %></p>
                            <p>Username: <%= user.getUsername() %></p>
                            <p>Email: <%= user.getEmail() %></p>
                            <p>Date of Birth: <%= user.getDob() %></p>
                            <p>Country: <%= user.getCountry() %></p>
                            <div class="buttons">
                                <form action="UpdateUserServlet" method="post">
                                    <input type="hidden" name="cnic" value="<%= user.getCnic() %>">
                                    <button type="submit" class="update-button">Update</button>
                                </form>
                                <form action="DeleteUserServlet" method="post">
                                    <input type="hidden" name="cnic" value="<%= user.getCnic() %>">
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
        function searchUser() {
            var searchQuery = document.getElementById("searchInput").value;
            // Send the search query to the SearchUserServlet
            window.location.href = "SearchUserServlet?searchQuery=" + encodeURIComponent(searchQuery);
        }
    </script>
</body>
</html>


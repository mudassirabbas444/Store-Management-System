package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ProcessUpdateProfileServlet")
public class ProcessUpdateProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean result = false;
        try {
            // Extract user attributes from request parameters
            String cnic = request.getParameter("cnic");
            String fullName = request.getParameter("fullName");
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String dob = request.getParameter("dob");
            String country = request.getParameter("country");
            User user = new User();
            user.setCnic(Long.parseLong(cnic));
            user.setFullName(fullName);
            user.setUsername(username);
            user.setPassword(password);
            user.setEmail(email);
            user.setDob(dob);
            user.setCountry(country);

            // Call the updateUser method from the UserDAO class to update the user in the database
            UserDAM userDAO = new UserDAM();
            result = userDAO.updateUser(user);
        } catch (NullPointerException | NumberFormatException e) {
            // Set a request attribute to indicate an error
            String errorMessage = "Invalid Values";
            request.setAttribute("errorMessage", errorMessage);
        }

        // Set a request attribute to indicate success or failure of the operation
        if (result) {
            String successMessage = "User Updated Successfully";
            request.setAttribute("successMessage", successMessage);
        } else {
            String errorMessage = "Error updating User. Please try again.";
            request.setAttribute("errorMessage", errorMessage);
        }
        response.sendRedirect("Client.jsp");
    }
}

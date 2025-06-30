package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{
         // Extract user attributes from request parameters
        String cnic = request.getParameter("cnic");
        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String dob = request.getParameter("dob");
        String country = request.getParameter("country");

        // Create a User object
        User user = new User();
        user.setCnic(Long.parseLong(cnic));
        user.setFullName(fullName);
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setDob(dob);
        user.setCountry(country);

        // Call the addUser method from the UserDAO class to add the user to the database
        UserDAM userDAO = new UserDAM();
        boolean result = userDAO.updateUser(user);
        if(result){
            String errorMessage = "Profile Updated Successfully";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Client.jsp");
        }
        else{
            String errorMessage = "Profiel Not Updated";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Client.jsp");
        }
        }
        catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Client.jsp");
        }
    }
}

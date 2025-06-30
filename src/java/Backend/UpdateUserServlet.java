package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateUserServlet")
public class UpdateUserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the CNIC from the request parameter
        try{
        String cnic = request.getParameter("cnic");
        
        // Fetch the user details based on the CNIC
        UserDAM userDAM = new UserDAM();
        User user = userDAM.searchUserbyCnic(Long.parseLong(cnic));
        
        // Set the user as an attribute in the request
        request.setAttribute("user", user);
        
        // Redirect to the UpdateUser.jsp page
        request.getRequestDispatcher("UpdateUser.jsp").forward(request, response);}
            catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Users.jsp");
        }
    }
}

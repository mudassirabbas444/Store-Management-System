package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the product name or product ID from the request parameter
        String cnic = request.getParameter("cnic");
        
        // Fetch the product details based on the product name or product ID
        UserDAM userDAM = new UserDAM();
        boolean result = userDAM.deleteUser(Long.parseLong(cnic));
           if(result){
            String errorMessage = "User Deleted Successfully";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Users.jsp");
        }
        else{
           String errorMessage = "User Not Deleted";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
        // Redirect to the UpdateProduct.jsp page
        response.sendRedirect("Users.jsp");}
        // Redirect to the UpdateProduct.jsp page
        
    }
}

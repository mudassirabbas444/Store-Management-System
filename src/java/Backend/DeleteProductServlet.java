package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteProductServlet")
public class DeleteProductServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the product name or product ID from the request parameter
        String productId = request.getParameter("id");
        
        // Fetch the product details based on the product name or product ID
        ProductDAM productDAM = new ProductDAM();
        boolean result = productDAM.deleteProduct(Integer.parseInt(productId));
        
        if(result){
            String errorMessage = "Product Deleted Successfully";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Products.jsp");
        }
        else{
           String errorMessage = "Product Not Deleted";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
        // Redirect to the UpdateProduct.jsp page
        response.sendRedirect("Products.jsp");}
    }
}

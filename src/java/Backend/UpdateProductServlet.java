package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateProductServlet")
public class UpdateProductServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the product name or product ID from the request parameter
        String productId = request.getParameter("id");
        
        // Fetch the product details based on the product name or product ID
        ProductDAM productDAM = new ProductDAM();
        Product product = productDAM.searchProduct(Integer.parseInt(productId));
       productDAM.updateProduct(product);
       // Set the product as an attribute in the request
        request.setAttribute("product", product);
        
        // Redirect to the UpdateProduct.jsp page
        request.getRequestDispatcher("UpdateProduct.jsp").forward(request, response);
    }
}

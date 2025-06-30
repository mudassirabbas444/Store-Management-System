package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PurchaseProductServlet")
public class PurchaseProductServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {  
               // Get the productId parameter from the request
        String productId = request.getParameter("productId");

        // You can do some processing with the productId if needed

        // Set the productId as an attribute in the request
        request.setAttribute("productId", productId);

        // Forward the request to Purchase.jsp along with the productId attribute
        request.getRequestDispatcher("Purchase.jsp").forward(request, response);
    }
}

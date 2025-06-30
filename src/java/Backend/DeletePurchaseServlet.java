package Backend;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeletePurchaseServlet")
public class DeletePurchaseServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the product name or product ID from the request parameter
        String productId = request.getParameter("id");
        
        // Fetch the product details based on the product name or product ID
        PurchaseDAM purchaseDAM = new PurchaseDAM();
        boolean result = purchaseDAM.deletePurchase(Integer.parseInt(productId));
        
        if(result){
            response.sendRedirect("Purchases.jsp");
        }
        else{
           String errorMessage = "Product Not Deleted";
        response.sendRedirect("Purchases.jsp");}
    }
}

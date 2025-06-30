package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdatePurchaseServlet")
public class UpdatePurchaseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the purchase ID from the request parameter
        String purchaseId = request.getParameter("id");
        try{
        // Parse the purchase ID to an integer value
        int id = Integer.parseInt(purchaseId);

        // You can retrieve the purchase details based on the ID from the PurchaseDAM
        // For example, you can use the id to retrieve the specific purchase using PurchaseDAM's method like:
        PurchaseDAM purchaseDAM = new PurchaseDAM();
        Purchase purchase = purchaseDAM.searchPurchaseById(id);

        // After retrieving the purchase, you can set the purchase details as request attributes
        // to populate the update form fields.
        request.setAttribute("purchase", purchase);

        // Forward the request to the updatePurchaseForm.jsp where the form fields will be populated with the existing data.
        request.getRequestDispatcher("UpdatePurchase.jsp").forward(request, response);
        }
            catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Purchases.jsp");
        }
    }
}

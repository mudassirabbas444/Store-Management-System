package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Random;

@WebServlet("/processUpdatePurchaseServlet")
public class ProcessUpdatePurchaseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean result = false;
        try {
            // Extract purchase attributes from request parameters
            int id = Integer.parseInt(request.getParameter("purchaseId"));
            String cnic = request.getParameter("cnic");
            String name = request.getParameter("name");
            String address = request.getParameter("address");
            String productName = request.getParameter("productName");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
             double amount = Double.parseDouble(request.getParameter("amount"));

            // Create a Purchase object
            Purchase purchase = new Purchase();
            purchase.setId(id);
            purchase.setCnic(Long.parseLong(cnic));
            purchase.setPersonName(name);
            purchase.setAddress(address);
            purchase.setProductName(productName);
            purchase.setQuantity(quantity);
            purchase.setAmount(amount);

            // Call the updatePurchase method from the PurchaseDAM class to update the purchase in the database
            PurchaseDAM purchaseDAO = new PurchaseDAM();
            result = purchaseDAO.updatePurchase(purchase);
        } catch (NullPointerException | NumberFormatException e) {
            String errorMessage = "Invalid Values";
            request.setAttribute("errorMessage", errorMessage);
        }

        // Set a request attribute to indicate success or failure of the operation
        if (result) {
            String successMessage = "Purchase Updated Successfully";
            request.setAttribute("successMessage", successMessage);
        } else {
            String errorMessage = "Error updating Purchase. Please try again.";
            request.setAttribute("errorMessage", errorMessage);
        }

        response.sendRedirect("Purchases.jsp");
    }
}

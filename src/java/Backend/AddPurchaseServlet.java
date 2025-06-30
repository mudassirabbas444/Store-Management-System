package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Random;

@WebServlet("/addPurchaseServlet")
public class AddPurchaseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         boolean result=false;
        // Extract purchase attributes from request parameters
        try{
        String cnic = request.getParameter("cnic");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String productName = request.getParameter("productName");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double amount = Double.parseDouble(request.getParameter("amount"));

        // Create a Purchase object
        Purchase purchase = new Purchase();
        Random r = new Random();
        purchase.setId(r.nextInt(111928));
        purchase.setCnic(Long.parseLong(cnic));
        purchase.setPersonName(name);
        purchase.setAddress(address);
        purchase.setProductName(productName);
        purchase.setQuantity(quantity);
        purchase.setAmount(amount);

        // Call the addPurchase method from the PurchaseDAM class to add the purchase to the database
        PurchaseDAM purchaseDAO = new PurchaseDAM();
       result = purchaseDAO.addPurchase(purchase);
        }
         
        catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Purchases.jsp");
        }
        // Reload the page with a message indicating the success/failure of the operation
        if (result) {
             String errorMessage = "Purchase Added Successfully";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Purchases.jsp");
        } else {
            String errorMessage = "Error adding Purchase. Please try again.";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Purchases.jsp");
        }
    }
}

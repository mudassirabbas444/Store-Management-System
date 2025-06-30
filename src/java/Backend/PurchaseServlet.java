package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import static java.lang.System.out;
import java.util.Random;

@WebServlet("/PurchaseServlet")
public class PurchaseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {  
       boolean result=false;
       String alertMessage=null;
        // Extract purchase attributes from request parameters
        try{
        String cnic = request.getParameter("cnic");
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String productName = request.getParameter("productName");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double price = Double.parseDouble(request.getParameter("price"));

        // Create a Purchase object
        Purchase purchase = new Purchase();
        Random r = new Random();
        purchase.setId(r.nextInt(111928));
        purchase.setCnic(Long.parseLong(cnic));
        purchase.setPersonName(name);
        purchase.setAddress(address);
        purchase.setProductName(productName);
        purchase.setQuantity(quantity);
        purchase.setAmount(price*quantity);

        // Call the addPurchase method from the PurchaseDAM class to add the purchase to the database
        PurchaseDAM purchaseDAO = new PurchaseDAM();
       result = purchaseDAO.addPurchase(purchase);
        
         
         if (result) {
             alertMessage = "Purchase successful!";
            } else {
                alertMessage = "Purchase failed!";
            }
        } 
         catch (NullPointerException | NumberFormatException e) {
             System.out.println(e);
            alertMessage = "Invalid Values";
        }

        // Show the alert message using JavaScript
         out.println("<script>alert('" + alertMessage + "');</script>");

        // Redirect back to the Client.jsp page
        response.sendRedirect("Client.jsp");
    }
    }


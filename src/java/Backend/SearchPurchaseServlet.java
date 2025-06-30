package Backend;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SearchPurchaseServlet")
public class SearchPurchaseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the search query from the request parameter
        String searchQuery = request.getParameter("searchQuery");

        // Call the searchPurchase method of PurchaseDAM to get the search results
        try{
        PurchaseDAM purchaseDAM = new PurchaseDAM();
        List<Purchase> searchResults = purchaseDAM.searchPurchase(Integer.parseInt(searchQuery));
        request.setAttribute("searchResults", searchResults);
        request.getRequestDispatcher("Purchases.jsp").forward(request, response);
        }
           
        catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Purchases.jsp");
        }
        // Forward the search results to the JSP page
        
    }
}

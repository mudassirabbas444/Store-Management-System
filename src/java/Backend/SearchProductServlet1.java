package Backend;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SearchProductServlet1")
public class SearchProductServlet1 extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);}
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        // Get the search query from the request parameter
        String searchQuery = request.getParameter("searchQuery");

        // Call the searchProduct method of ProductDAM to get the search results
        ProductDAM productDAM = new ProductDAM();
        List<Product> searchResults = productDAM.searchProducts(searchQuery);

        // Forward the search results to the JSP page
        request.setAttribute("searchResults", searchResults);
        request.getRequestDispatcher("Products.jsp").forward(request, response);
    }
}

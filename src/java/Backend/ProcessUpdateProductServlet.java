package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Random;

@WebServlet("/processUpdateProductServlet")
public class ProcessUpdateProductServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Extract product attributes from request parameters
        boolean result = false;
        // Extract product attributes from request parameters
        try {
            int id = Integer.parseInt(request.getParameter("productId"));
            String name = request.getParameter("productName");
            String category = request.getParameter("productCategory");
            String description = request.getParameter("productDescription");
            double price = Double.parseDouble(request.getParameter("productPrice"));
            int stock = Integer.parseInt(request.getParameter("productStock"));
            Product product = new Product();
            product.setId(id);
            product.setName(name);
            product.setCategory(category);
            product.setDescription(description);
            product.setPrice(price);
            product.setStock(stock);

            // Call the updateProduct method from the ProductDAM class to update the product in the database
            ProductDAM productDAO = new ProductDAM();
            result = productDAO.updateProduct(product);
        } catch (NullPointerException | NumberFormatException e) {
            // Set a request attribute to indicate an error
            request.setAttribute("errorMessage", "Invalid Values");
        }

        // Set a request attribute to indicate success or failure of the operation
        if (result) {
            request.setAttribute("successMessage", "Product Updated Successfully");
        } else {
            request.setAttribute("errorMessage", "Error updating product. Please try again.");
        }

        // Forward the request to "Products.jsp"
        // The messages set as attributes will be accessible in "Products.jsp"
       response.sendRedirect("Products.jsp");
    }
}

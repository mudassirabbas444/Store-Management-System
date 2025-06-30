package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Random;

@WebServlet("/addProductServlet")
public class AddProductServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        boolean result=false;
        // Extract product attributes from request parameters
        try{
        String name = request.getParameter("productName");
        String category = request.getParameter("productCategory");
        String description = request.getParameter("productDescription");
        double price = Double.parseDouble(request.getParameter("productPrice"));
        int stock = Integer.parseInt(request.getParameter("productStock"));

        // Create a Product object
        Product product = new Product();
        Random r=new Random();
        product.setId(r.nextInt(111928));
        product.setName(name);
        product.setCategory(category);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);

        // Call the addProduct method from the ProductDAM class to add the product to the database
        ProductDAM productDAO = new ProductDAM();
       result=  productDAO.addProduct(product);
        }
        
        catch(NullPointerException | NumberFormatException e){
             String errorMessage = "Invalid Values";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Products.jsp");
        }
        // Reload the page with a message indicating that the product has been added
        if(result){
            String errorMessage = "Product Added Successfully";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Products.jsp");
        }
        else{
            String errorMessage = "Error adding product. Please try again.";
            String script = "<script>alert('" + errorMessage + "');</script>";
            response.setContentType("text/html");
            response.getWriter().write(script);
            response.sendRedirect("Products.jsp");}
 
    }
}

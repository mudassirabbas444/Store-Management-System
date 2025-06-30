package Backend;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/SearchUserServlet")
public class SearchUserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String searchQuery = request.getParameter("searchQuery");
    List<User> searchResults;

    try {
        // Implement the search logic here, e.g., using UserDAM to search for users based on the searchQuery
        // For simplicity, let's assume that UserDAM has a method called searchUsersByQuery(searchQuery) that returns a list of users matching the query.
        UserDAM userDAM = new UserDAM();
        searchResults = userDAM.searchUser(Long.parseLong(searchQuery)); // Assuming a method searchUsersByQuery is available in UserDAM
        request.setAttribute("searchResults", searchResults);
        request.getRequestDispatcher("Users.jsp").forward(request, response);
    } catch (NullPointerException | NumberFormatException e) {
        String errorMessage = "Invalid Values";
        String script = "<script>alert('" + errorMessage + "');</script>";
        response.setContentType("text/html");
        response.getWriter().write(script);
        response.sendRedirect("Users.jsp");
    }
}

}

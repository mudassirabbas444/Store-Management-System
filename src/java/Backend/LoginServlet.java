package Backend;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        LoginDAM login=new LoginDAM();
        UserDAM userDAM=new UserDAM();
        if (login.Login(username, password)) {
            HttpSession session = request.getSession();
            User user = userDAM.getUserDetails(username); 
            session.setAttribute("user", user);
            response.sendRedirect("Client.jsp");
        } else {
            response.sendRedirect("index.jsp?message=invalid useraname or password");
        }
    }
}

package quiz;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;

// GET: shows the form.  POST: creates the account.
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || !username.matches("[A-Za-z0-9_]{3,30}")
                || password == null || password.length() < 4) {
            request.setAttribute("error", "Username: 3-30 letters, digits or _. Password: at least 4 characters.");
        } else {
            try {
                if (new UserDAO().register(username, password)) {
                    response.sendRedirect("login?registered=1");
                    return;
                }
                request.setAttribute("error", "That username is already taken.");
            } catch (SQLException e) {
                throw new ServletException("Database error", e);
            }
        }
        doGet(request, response);
    }
}

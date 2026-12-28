package quiz;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;

// GET: shows the form (reads the cookie).  POST: checks the login.
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Cookie[] cookies = request.getCookies();   // null when there are none
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username") && c.getValue().matches("[A-Za-z0-9_]{3,30}")) {
                    request.setAttribute("remembered", c.getValue());
                }
            }
        }
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String user = null;

        try {
            if (username != null && password != null) {
                user = new UserDAO().login(username, password);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }

        if (user == null) {
            request.setAttribute("error", "Invalid username or password.");
            doGet(request, response);
            return;
        }

        // start a fresh session for the logged in user
        request.getSession().invalidate();
        HttpSession session = request.getSession();
        session.setAttribute("name", user);

        // "Remember me": save the username (never the password) for 7 days
        boolean remember = request.getParameter("remember") != null;
        Cookie cookie = new Cookie("username", remember ? user : "");
        cookie.setMaxAge(remember ? 7 * 24 * 60 * 60 : 0);   // 0 deletes it
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        response.sendRedirect("quiz");
    }
}

package quiz;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/leaderboard")
public class LeaderboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String name = (String) session.getAttribute("name");
        if (name == null) {
            response.sendRedirect("login");
            return;
        }
        try {
            request.setAttribute("rows", new QuizDAO().getLeaderboard());
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
        request.getRequestDispatcher("/WEB-INF/leaderboard.jsp").forward(request, response);
    }
}

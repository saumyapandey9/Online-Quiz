package quiz;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/topics")
public class TopicServlet extends HttpServlet {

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
            request.setAttribute("topics", new QuizDAO().getTopics());
            request.setAttribute("stats", new QuizDAO().getStats(name));
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
        request.getRequestDispatcher("/WEB-INF/topics.jsp").forward(request, response);
    }
}

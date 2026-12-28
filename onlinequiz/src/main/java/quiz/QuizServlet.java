package quiz;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Loads the questions and shows them
@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        if (session.getAttribute("name") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        session.removeAttribute("score");   // allows a new attempt

        try {
            List<Question> questions = new QuizDAO().getQuestions();
            session.setAttribute("questions", questions);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }

        request.getRequestDispatcher("/WEB-INF/quiz.jsp").forward(request, response);
    }
}

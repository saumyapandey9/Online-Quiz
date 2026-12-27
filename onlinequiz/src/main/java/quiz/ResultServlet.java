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

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String name = (String) session.getAttribute("name");
        List<Question> questions = (List<Question>) session.getAttribute("questions");

        if (name == null || questions == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        // score only once, even if the form is sent again
        if (session.getAttribute("score") == null) {
            int score = 0;
            for (Question q : questions) {
                String answer = request.getParameter("q" + q.getId());
                if (String.valueOf(q.getCorrectOption()).equals(answer)) {
                    score++;
                }
            }

            try {
                new QuizDAO().saveResult(name, score, questions.size());
            } catch (SQLException e) {
                throw new ServletException("Database error", e);
            }
            session.setAttribute("score", score);
        }

        response.sendRedirect("result");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getSession().getAttribute("score") == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/result.jsp").forward(request, response);
    }
}

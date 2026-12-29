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

        Long start = (Long) session.getAttribute("startTime");
        String topic = (String) session.getAttribute("topic");

        // the server checks the time (5 extra seconds for the network)
        if (session.getAttribute("score") == null
                && System.currentTimeMillis() - start > (QuizServlet.TIME_LIMIT + 5) * 1000L) {
            session.removeAttribute("questions");
            response.sendRedirect("topics?timeup=1");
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
                new QuizDAO().saveResult(name, topic, score, questions.size());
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

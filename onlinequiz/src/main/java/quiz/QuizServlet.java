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

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    public static final int TIME_LIMIT = 300;    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        if (session.getAttribute("name") == null) {
            response.sendRedirect("login");
            return;
        }

        String topic = request.getParameter("topic");
        Long start = (Long) session.getAttribute("startTime");

        // Start a new attempt, unless this one is still running (so refresh does not reset the timer)
        boolean running = start != null && session.getAttribute("score") == null
                && topic != null && topic.equals(session.getAttribute("topic"))
                && System.currentTimeMillis() - start < TIME_LIMIT * 1000L;

        if (!running) {
            try {
                List<Question> questions = new QuizDAO().getQuestions(topic);
                if (questions.isEmpty()) {
                    response.sendRedirect("topics");
                    return;
                }
                session.setAttribute("questions", questions);
            } catch (SQLException e) {
                throw new ServletException("Database error", e);
            }
            start = System.currentTimeMillis();
            session.setAttribute("topic", topic);
            session.setAttribute("startTime", start);
            session.removeAttribute("score");
        }

        long secondsLeft = TIME_LIMIT - (System.currentTimeMillis() - start) / 1000;
        request.setAttribute("secondsLeft", secondsLeft);
        request.getRequestDispatcher("/WEB-INF/quiz.jsp").forward(request, response);
    }
}

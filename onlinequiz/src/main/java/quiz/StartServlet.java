package quiz;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/start")
public class StartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");

        if (name == null || name.trim().isEmpty()) {
            response.sendRedirect("index.jsp");
            return;
        }

        // remove the previous student's data
        request.getSession().invalidate();
        HttpSession session = request.getSession();
        session.setAttribute("name", name.trim());

        response.sendRedirect("quiz");
    }
}

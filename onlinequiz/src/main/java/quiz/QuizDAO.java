package quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {

    public List<Question> getQuestions() throws SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String[] options = {
                    rs.getString("option1"), rs.getString("option2"),
                    rs.getString("option3"), rs.getString("option4")
                };
                list.add(new Question(rs.getInt("id"), rs.getString("question"),
                                      options, rs.getInt("correct_option")));
            }
        }
        return list;
    }

    public void saveResult(String name, int score, int total) throws SQLException {
        String sql = "INSERT INTO results (student_name, score, total) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, score);
            ps.setInt(3, total);
            ps.executeUpdate();
        }
    }
}

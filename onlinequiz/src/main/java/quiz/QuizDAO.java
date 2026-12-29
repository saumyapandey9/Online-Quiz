package quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

// All database work is in this class
public class QuizDAO {

    public List<String> getTopics() throws SQLException {
        List<String> topics = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT DISTINCT topic FROM questions ORDER BY topic");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                topics.add(rs.getString("topic"));
            }
        }
        return topics;
    }

    public List<Question> getQuestions(String topic) throws SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE topic = ? ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, topic);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String[] options = {
                        rs.getString("option1"), rs.getString("option2"),
                        rs.getString("option3"), rs.getString("option4")
                    };
                    list.add(new Question(rs.getInt("id"), rs.getString("question"),
                                          options, rs.getInt("correct_option")));
                }
            }
        }
        return list;
    }

    public void saveResult(String name, String topic, int score, int total) throws SQLException {
        String sql = "INSERT INTO results (student_name, topic, score, total) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, topic);
            ps.setInt(3, score);
            ps.setInt(4, total);
            ps.executeUpdate();
        }
    }

    // one student's attempts, newest first: date, topic, score
    public List<String[]> getHistory(String name) throws SQLException {
        String sql = "SELECT taken_at, topic, score, total FROM results WHERE student_name = ? ORDER BY id DESC";
        List<String[]> rows = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String date = new SimpleDateFormat("dd MMM, hh:mm a").format(rs.getTimestamp("taken_at"));
                    rows.add(new String[] { date, rs.getString("topic"),
                                            rs.getInt("score") + " / " + rs.getInt("total") });
                }
            }
        }
        return rows;
    }

    // top 10: each student's best score in each topic
    public List<String[]> getLeaderboard() throws SQLException {
        String sql = "SELECT student_name, topic, MAX(score) AS best, MAX(total) AS total "
                   + "FROM results GROUP BY student_name, topic ORDER BY best DESC, student_name LIMIT 10";
        List<String[]> rows = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new String[] { rs.getString("student_name"), rs.getString("topic"),
                                        rs.getInt("best") + " / " + rs.getInt("total") });
            }
        }
        return rows;
    }

    // summary boxes on the home page: attempts, best score, rank
    public String[] getStats(String name) throws SQLException {
        String mine = "SELECT COUNT(*), MAX(score) FROM results WHERE student_name = ?";
        String better = "SELECT COUNT(*) FROM (SELECT student_name FROM results "
                      + "GROUP BY student_name HAVING MAX(score) > ?) AS b";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(mine)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                int attempts = rs.getInt(1);
                int best = rs.getInt(2);
                if (attempts == 0) {
                    return new String[] { "0", "-", "-" };
                }
                try (PreparedStatement ps2 = con.prepareStatement(better)) {
                    ps2.setInt(1, best);
                    try (ResultSet rs2 = ps2.executeQuery()) {
                        rs2.next();
                        return new String[] { String.valueOf(attempts), best + " / 10", "#" + (rs2.getInt(1) + 1) };
                    }
                }
            }
        }
    }
}

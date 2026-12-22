package infrastructure.repository.db;

import domain.model.StudyPlan;
import domain.repository.StudyPlanRepository;
import java.sql.*;
import java.util.*;

public class StudyPlanRepositoryH2 implements StudyPlanRepository {
    private final Connection connection;

    public StudyPlanRepositoryH2(Connection connection) throws SQLException {
        this.connection = connection;
        try (var st = connection.createStatement()) {
            st.execute("""
                    create table if not exists study_plan (
                        student_email varchar(255), course_id int,
                        created_at timestamp default current_timestamp,
                        primary key (student_email, course_id))
                    """);
        }
    }

    public List<Integer> ids(String email) {
        String sql = "select course_id from study_plan where student_email = ?";
        try (var st = connection.prepareStatement(sql)) {
            st.setString(1, email);
            var ids = new ArrayList<Integer>();
            try (var rows = st.executeQuery()) {
                while (rows.next()) ids.add(rows.getInt(1));
            }
            return ids;
        } catch (SQLException e) {
            throw new IllegalStateException("Ошибка чтения плана", e);
        }
    }

    public void add(StudyPlan entry) {
        String sql = "insert into study_plan(student_email, course_id) values (?, ?)";
        try (var st = connection.prepareStatement(sql)) {
            st.setString(1, entry.email());
            st.setInt(2, entry.courseId());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Ошибка сохранения плана", e);
        }
    }
}

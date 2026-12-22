package course.internal.infrastructure.database.jdbc;

import course.internal.domain.*;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.*;
import java.util.*;
import org.springframework.jdbc.support.GeneratedKeyHolder;

@Repository
public class CourseRepositoryJdbcImpl implements CourseRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Course> mapper = (rs, row) ->
            new Course(rs.getInt("id"), rs.getString("title"),
                    rs.getString("description"));

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Course save(Course course) {
        var keys = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            String sql = "insert into course(title, description) values (?, ?)";
            var st = connection.prepareStatement(sql, new String[]{"id"});
            st.setString(1, course.title());
            st.setString(2, course.description());
            return st;
        }, keys);
        int id = Objects.requireNonNull(keys.getKey()).intValue();
        return new Course(id, course.title(), course.description());
    }

    public List<Course> findAll() {
        return jdbc.query("select * from course order by id", mapper);
    }

    public Optional<Course> findById(Integer id) {
        try {
            return Optional.ofNullable(jdbc.queryForObject(
                    "select * from course where id = ?", mapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }
}

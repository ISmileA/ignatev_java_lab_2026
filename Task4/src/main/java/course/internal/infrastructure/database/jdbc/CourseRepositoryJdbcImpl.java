package course.internal.infrastructure.database.jdbc;

import course.internal.domain.*;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.*;
import java.util.*;
import org.springframework.context.annotation.Primary;

@Primary
@Repository
public class CourseRepositoryJdbcImpl implements CourseRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Course> mapper = (rs, row) ->
            new Course(rs.getInt("id"), rs.getString("title"),
                    rs.getString("description"));

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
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

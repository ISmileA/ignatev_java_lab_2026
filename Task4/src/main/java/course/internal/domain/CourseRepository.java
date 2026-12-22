package course.internal.domain;

import java.util.*;

public interface CourseRepository {
    List<Course> findAll();
    Optional<Course> findById(Integer id);
}

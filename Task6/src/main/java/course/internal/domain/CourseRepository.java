package course.internal.domain;

import java.util.*;

public interface CourseRepository {
    Course save(Course course);
    List<Course> findAll();
    Optional<Course> findById(Integer id);
}

package course.internal;

import course.*;
import course.internal.domain.*;
import org.springframework.stereotype.*;
import java.util.*;

@Component
public class CourseService implements CourseApi {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<CourseInfo> getCourses() {
        return repository.findAll().stream().map(this::toInfo).toList();
    }

    public CourseInfo getCourse(Integer id) {
        Course course = repository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Курс с id " + id + " не найден"));
        return toInfo(course);
    }

    private CourseInfo toInfo(Course c) {
        return new CourseInfo(c.id(), c.title(), c.description());
    }
}

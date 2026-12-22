package course.internal;

import course.*;
import course.internal.domain.*;
import org.springframework.stereotype.*;
import java.util.*;

@Service
public class CourseService implements CourseApi {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public CourseInfo createCourse(CreateCourseInfo info) {
        var course = new Course(null, info.title(), info.description());
        return toInfo(repository.save(course));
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

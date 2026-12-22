package course.internal;

import course.*;
import course.internal.domain.*;
import org.springframework.stereotype.*;
import java.util.*;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
@Service
public class CourseService implements CourseApi {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CourseInfo createCourse(CreateCourseInfo info) {
        Course course = new Course(info.title(), info.description());
        info.lessons().forEach(course::addLesson);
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
        var titles = c.lessons().stream().map(Lesson::title).toList();
        return new CourseInfo(c.id(), c.title(), c.description(), titles);
    }
}

package course.internal;

import course.*;
import course.internal.domain.*;
import org.springframework.stereotype.*;
import java.util.*;

@Service
public class CourseService implements CourseApi {
    private final CourseRepository repository;
    private final Optional<CourseNotifier> notifier;

    public CourseService(CourseRepository repository,
                         Optional<CourseNotifier> notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }

    public List<CourseInfo> getCourses() {
        return repository.findAll().stream().map(this::toInfo).toList();
    }

    public CourseInfo getCourse(Integer id) {
        Course course = repository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Курс с id " + id + " не найден"));
        notifier.ifPresent(n -> n.opened(course.title()));
        return toInfo(course);
    }

    private CourseInfo toInfo(Course c) {
        return new CourseInfo(c.id(), c.title(), c.description());
    }
}

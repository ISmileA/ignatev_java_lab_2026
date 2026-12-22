package application.usecase;

import domain.model.*;
import domain.repository.*;
import java.util.List;

public record GetAllCoursesUseCase(
        CourseRepository courses) {
    public List<Course> all() {
        return courses.all();
    }
}

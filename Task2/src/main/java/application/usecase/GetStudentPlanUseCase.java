package application.usecase;

import domain.model.*;
import domain.repository.*;
import java.util.List;

public record GetStudentPlanUseCase(
        StudentRepository students,
        CourseRepository courses,
        StudyPlanRepository plans) {
    public List<Course> plan(String email) {
        if (!students.exists(email)) {
            throw new IllegalArgumentException("Студент не найден");
        }
        var ids = plans.ids(email);
        return courses.all().stream().filter(c -> ids.contains(c.id())).toList();
    }
}

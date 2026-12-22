package application.usecase;

import domain.model.*;
import domain.repository.*;
import java.util.List;

public record AddCourseToPlanUseCase(
        StudentRepository students,
        CourseRepository courses,
        StudyPlanRepository plans) {
    public void add(String email, int id) {
        if (!students.exists(email)) {
            throw new IllegalArgumentException("Студент не найден");
        }
        if (courses.all().stream().noneMatch(c -> c.id() == id)) {
            throw new IllegalArgumentException("Курс с id " + id + " не найден");
        }
        if (plans.ids(email).contains(id)) {
            throw new IllegalArgumentException("Курс уже есть в плане");
        }
        plans.add(new StudyPlan(email, id));
    }
}

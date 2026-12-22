package service;

import entities.*;
import repository.*;
import java.util.List;

public record StudyService(StudentRepository students,
                           CourseRepository courses,
                           StudyPlanRepository plans) {

    public List<Course> all() {
        return courses.all();
    }

    public List<Course> plan(String email) {
        if (!students.exists(email)) {
            throw new IllegalArgumentException("Студент не найден");
        }
        var ids = plans.ids(email);
        return courses.all().stream().filter(c -> ids.contains(c.id())).toList();
    }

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

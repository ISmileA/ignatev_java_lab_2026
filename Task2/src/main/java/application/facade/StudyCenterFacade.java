package application.facade;

import application.usecase.*;
import domain.model.Course;
import java.util.List;

public record StudyCenterFacade(GetAllCoursesUseCase catalog,
        GetStudentPlanUseCase read, AddCourseToPlanUseCase write) {
    public List<Course> all() {
        return catalog.all();
    }

    public List<Course> plan(String email) {
        return read.plan(email);
    }

    public void add(String email, int id) {
        write.add(email, id);
    }
}

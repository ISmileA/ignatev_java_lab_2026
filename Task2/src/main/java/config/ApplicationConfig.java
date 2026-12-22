package config;

import application.facade.StudyCenterFacade;
import application.usecase.*;
import domain.repository.StudyPlanRepository;
import infrastructure.repository.db.StudyPlanRepositoryH2;
import infrastructure.repository.memory.*;
import presentation.console.ConsoleApp;
import java.sql.*;

public class ApplicationConfig implements AutoCloseable {
    private static final boolean USE_H2 = true;
    private Connection connection;

    public ConsoleApp build() throws SQLException {
        var students = new StudentRepositoryInMemoryImpl();
        var courses = new CourseRepositoryInMemoryImpl();
        StudyPlanRepository plans;
        if (USE_H2) {
            connection = DriverManager.getConnection("jdbc:h2:file:./plan", "sa", "");
            plans = new StudyPlanRepositoryH2(connection);
        } else {
            plans = new StudyPlanRepositoryInMemoryImpl();
        }
        var facade = new StudyCenterFacade(new GetAllCoursesUseCase(courses),
                new GetStudentPlanUseCase(students, courses, plans),
                new AddCourseToPlanUseCase(students, courses, plans));
        return new ConsoleApp(facade, "student@kfu.ru");
    }

    public void close() throws SQLException {
        if (connection != null) connection.close();
    }
}

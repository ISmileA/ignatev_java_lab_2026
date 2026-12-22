import repository.*;
import service.StudyService;
import view.ConsoleApp;

public class Main {
    public static void main(String[] args) {
        var service = new StudyService(new StudentRepositoryInMemoryImpl(),
                new CourseRepositoryInMemoryImpl(),
                new StudyPlanRepositoryInMemoryImpl());
        new ConsoleApp(service, "student@kfu.ru").run();
    }
}

package app;

import config.ApplicationConfig;
import course.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (var ctx = new AnnotationConfigApplicationContext(ApplicationConfig.class)) {
            var api = ctx.getBean(CourseApi.class);
            var first = api.createCourse(new CreateCourseInfo(
                    "Java", "Введение в ООП",
                    List.of("Классы", "Наследование", "Интерфейсы")));
            api.getCourses().forEach(System.out::println);
            System.out.println(api.getCourse(first.id()));
        }
    }
}

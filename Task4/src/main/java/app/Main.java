package app;

import config.ApplicationConfig;
import course.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import course.internal.PreviewCatalog;

public class Main {
    public static void main(String[] args) {
        try (var ctx = new AnnotationConfigApplicationContext(ApplicationConfig.class)) {
            var api = ctx.getBean(CourseApi.class);
            api.getCourses().forEach(System.out::println);
            System.out.println(api.getCourse(1));
            try {
                System.out.println(api.getCourse(999));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(ctx.getBean(PreviewCatalog.class).titles());
        }
    }
}

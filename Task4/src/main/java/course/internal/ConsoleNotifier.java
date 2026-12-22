package course.internal;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Profile;

@Component
@Profile("notify")
public class ConsoleNotifier implements CourseNotifier {
    public void opened(String title) {
        System.out.println("Открыт курс \"" + title + "\"");
    }
}

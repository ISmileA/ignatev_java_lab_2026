package infrastructure.repository.memory;

import domain.model.*;
import domain.repository.*;
import java.util.*;

public class CourseRepositoryInMemoryImpl implements CourseRepository {
    public List<Course> all() {
        return List.of(new Course(1, "Основы Java"),
                new Course(2, "SQL"), new Course(3, "Spring"));
    }
}

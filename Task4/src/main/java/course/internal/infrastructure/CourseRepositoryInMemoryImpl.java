package course.internal.infrastructure;

import course.internal.domain.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository("memory")
public class CourseRepositoryInMemoryImpl implements CourseRepository {
    public List<Course> findAll() {
        return List.of(new Course(10, "Пробный курс", "Введение"));
    }

    public Optional<Course> findById(Integer id) {
        return findAll().stream().filter(c -> c.id().equals(id)).findFirst();
    }
}

package infrastructure.repository.memory;

import domain.model.*;
import domain.repository.*;
import java.util.*;

public class StudentRepositoryInMemoryImpl implements StudentRepository {
    private final List<Student> students =
            List.of(new Student("student@kfu.ru"));

    public boolean exists(String email) {
        return students.stream().anyMatch(s -> s.email().equals(email));
    }
}

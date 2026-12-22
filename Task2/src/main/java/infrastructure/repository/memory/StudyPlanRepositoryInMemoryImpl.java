package infrastructure.repository.memory;

import domain.model.*;
import domain.repository.*;
import java.util.*;

public class StudyPlanRepositoryInMemoryImpl implements StudyPlanRepository {
    private final Set<StudyPlan> entries = new LinkedHashSet<>();

    public List<Integer> ids(String email) {
        return entries.stream().filter(e -> e.email().equals(email))
                .map(StudyPlan::courseId).toList();
    }

    public void add(StudyPlan entry) {
        entries.add(entry);
    }
}

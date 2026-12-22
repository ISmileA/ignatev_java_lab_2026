package domain.repository;

import domain.model.*;
import java.util.List;

public interface StudyPlanRepository {
    List<Integer> ids(String email);
    void add(StudyPlan entry);
}

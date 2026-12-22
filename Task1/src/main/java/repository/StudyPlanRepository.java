package repository;

import entities.*;
import java.util.List;

public interface StudyPlanRepository {
    List<Integer> ids(String email);
    void add(StudyPlan entry);
}

package domain.repository;

import domain.model.*;
import java.util.List;

public interface StudentRepository {
    boolean exists(String email);
}

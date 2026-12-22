package repository;

import entities.*;
import java.util.List;

public interface StudentRepository {
    boolean exists(String email);
}

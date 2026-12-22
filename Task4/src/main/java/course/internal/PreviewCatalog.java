package course.internal;

import course.internal.domain.CourseRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PreviewCatalog {
    private final CourseRepository repository;

    public PreviewCatalog(@Qualifier("memory") CourseRepository repository) {
        this.repository = repository;
    }

    public List<String> titles() {
        return repository.findAll().stream().map(c -> c.title()).toList();
    }
}

package course.internal.infrastructure;

import course.internal.domain.*;
import jakarta.persistence.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Repository
public class CourseRepositoryJpa implements CourseRepository {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Course save(Course course) {
        em.persist(course);
        return course;
    }

    public Optional<Course> findById(Integer id) {
        return Optional.ofNullable(em.find(Course.class, id));
    }

    public List<Course> findAll() {
        String jpql = "select distinct c from Course c "
                + "left join fetch c.lessons order by c.id";
        return em.createQuery(jpql, Course.class).getResultList();
    }
}

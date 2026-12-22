package course.internal.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String description;

    @OneToMany(mappedBy = "course", cascade = CascadeType.PERSIST)
    @OrderBy("id ASC")
    private Set<Lesson> lessons = new LinkedHashSet<>();

    protected Course() {}

    public Course(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public void addLesson(String title) {
        lessons.add(new Lesson(title, this));
    }

    public Integer id() { return id; }
    public String title() { return title; }
    public String description() { return description; }
    public Set<Lesson> lessons() { return Collections.unmodifiableSet(lessons); }
}

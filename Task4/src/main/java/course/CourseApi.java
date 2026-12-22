package course;

import java.util.List;

public interface CourseApi {
    List<CourseInfo> getCourses();
    CourseInfo getCourse(Integer id);
}

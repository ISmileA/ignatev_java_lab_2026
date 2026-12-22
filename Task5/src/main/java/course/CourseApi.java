package course;

import java.util.List;

public interface CourseApi {
    CourseInfo createCourse(CreateCourseInfo info);
    List<CourseInfo> getCourses();
    CourseInfo getCourse(Integer id);
}

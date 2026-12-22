package course;

import java.util.List;

public record CreateCourseInfo(String title, String description, List<String> lessons) {}

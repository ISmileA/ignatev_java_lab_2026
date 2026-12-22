package course;

import java.util.List;

public record CourseInfo(Integer id, String title, String description, List<String> lessons) {}

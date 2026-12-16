package it.academy.catalog.mapper;

import it.academy.catalog.dto.CourseResponse;
import it.academy.catalog.model.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {
    public CourseResponse toResponse(Course course) {
        return new CourseResponse(course.id(), course.title(), course.category(), course.durationHours());
    }
}

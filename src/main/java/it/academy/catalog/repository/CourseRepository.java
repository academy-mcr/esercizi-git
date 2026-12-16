package it.academy.catalog.repository;

import it.academy.catalog.model.Course;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseRepository {
    // The catalog has a fixed order and cannot be changed by a search.
    private final List<Course> courses = List.of(
            new Course(1, "Java Fundamentals", "Backend", 16, 800),
            new Course(2, "Git Essentials", "Tools", 4, 250),
            new Course(3, "Modern Java", "Backend", 12, 700),
            new Course(4, "Angular Basics", "Frontend", 16, 900),
            new Course(5, "Git for Java Teams", "Tools", 6, 350),
            new Course(6, "SQL Fundamentals", "Data", 8, 450)
    );

    public List<Course> findAll() {
        return courses;
    }
}

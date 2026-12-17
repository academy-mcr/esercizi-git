package it.academy;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    // I dati sono in memoria per rendere la demo indipendente dal database.
    record Course(String title, int hours) {}

    @GetMapping("/api/courses")
    public List<Course> courses() {
        return List.of(
                new Course("Git base", 4),
                new Course("Git Stretch", 3),
                new Course("Java moderno", 8)
        );
    }
}

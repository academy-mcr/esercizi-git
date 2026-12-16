package it.academy.catalog.controller;

import it.academy.catalog.dto.CourseResponse;
import it.academy.catalog.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public List<CourseResponse> list(@RequestParam(name = "title", required = false) String title) {
        return service.findAll(title);
    }
}

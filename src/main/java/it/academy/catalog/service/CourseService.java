package it.academy.catalog.service;

import it.academy.catalog.dto.CourseResponse;
import it.academy.catalog.mapper.CourseMapper;
import it.academy.catalog.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class CourseService {
    private final CourseRepository repository;
    private final CourseMapper mapper;

    public CourseService(CourseRepository repository, CourseMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // Keep the original order and never expose the internal course cost.
    public List<CourseResponse> findAll(String title) {
        String query = title == null ? "" : title.strip().toLowerCase(Locale.ROOT);
        return repository.findAll().stream()
            .filter(course -> course.title().toLowerCase(Locale.ROOT).contains(query))
            .map(mapper::toResponse)
            .toList();
    }
}

package it.academy.catalog.service;

import it.academy.catalog.dto.CourseResponse;
import it.academy.catalog.mapper.CourseMapper;
import it.academy.catalog.repository.CourseRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CourseServiceTest {
    private final CourseService service = new CourseService(new CourseRepository(), new CourseMapper());

    @Test
    void returnsSixCoursesWithoutFilters() {
        assertEquals(6, service.findAll(null).size());
    }

    @Test
    void matchesPartOfTheTitleInOrder() {
        assertEquals(List.of(1L, 6L), ids("undam"));
    }

    @Test
    void ignoresSurroundingSpacesAndCase() {
        assertEquals(List.of(2L, 5L), ids(" gIt "));
    }

    @Test
    void searchesTitlesOnly() {
        assertEquals(List.of(), ids("Backend"));
    }

    @Test
    void doesNotChangeTheCatalogAfterSearching() {
        assertEquals(List.of(1L, 3L, 5L), ids("JaVa"));
        assertEquals(List.of(1L, 2L, 3L, 4L, 5L, 6L), ids(null));
    }

    private List<Long> ids(String title) {
        return service.findAll(title).stream().map(CourseResponse::id).toList();
    }
}

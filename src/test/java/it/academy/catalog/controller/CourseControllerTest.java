package it.academy.catalog.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CourseControllerTest {
    @Autowired
    private MockMvc http;

    @Test
    void listsAllCoursesInCatalogOrder() throws Exception {
        http.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", contains(1, 2, 3, 4, 5, 6)));
    }

    @Test
    void returnsPublicFieldsOnly() throws Exception {
        http.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Java Fundamentals"))
                .andExpect(jsonPath("$[0].category").value("Backend"))
                .andExpect(jsonPath("$[0].durationHours").value(16))
                .andExpect(jsonPath("$[*].internalCost").isEmpty());
    }

    @Test
    void filtersPublicCoursesByTitle() throws Exception {
        http.perform(get("/api/courses").param("title", "JaVa"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", contains(1, 3, 5)))
                .andExpect(jsonPath("$[*].internalCost").isEmpty());
    }

    @Test
    void returnsAnEmptyListForUnknownTitles() throws Exception {
        http.perform(get("/api/courses").param("title", "Python"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void returnsTheFullCatalogForEmptyAndBlankTitles() throws Exception {
        for (String value : new String[]{"", "  "}) {
            http.perform(get("/api/courses").param("title", value))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[*].id", contains(1, 2, 3, 4, 5, 6)));
        }
    }
}

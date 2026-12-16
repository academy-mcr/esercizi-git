package it.academy.catalog.dto;

// Only these four fields belong to the public contract.
public record CourseResponse(long id, String title, String category, int durationHours) {
}

package it.academy.catalog.model;

// The internal training cost must never appear in the public API.
public record Course(long id, String title, String category, int durationHours, int internalCost) {
}

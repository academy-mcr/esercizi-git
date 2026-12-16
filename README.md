# Course Catalog · Team onboarding

**Start here** — [Traccia in italiano](docs/Assignment.md) · [Scheda di revisione](docs/Review.md)

Course Catalog is a working read-only Spring Boot 3.5.13 application using Java 21 and Maven Wrapper. Both title search and the ten automated tests are complete. No database, credentials, AI subscription or extra libraries are required. The service file deliberately contains inconsistent spacing and an unused import for the IDE exercise.

## Local setup

Open the folder containing pom.xml in IntelliJ IDEA, choose JDK 21 as the project SDK and import Maven dependencies. The first import requires network access. Run **Maven → Lifecycle → test**. All ten tests should pass. There is no need to run the server for this exercise.

Optional API preview: start CourseCatalogApplication and visit [the catalog](http://127.0.0.1:8080/api/courses) or [a title search](http://127.0.0.1:8080/api/courses?title=JaVa). The application binds to the local machine on port 8080. The root URL has no homepage.

## Public API

GET /api/courses accepts an optional title parameter. Search matches any part of the title, ignores case, trims outer whitespace and preserves the original order. Missing, empty or blank values return all six records. Unknown titles return an empty array with HTTP 200. Only titles are searched. The query JaVa returns IDs 1, 3 and 5. Python returns no results. More examples are in docs/Requests.http.

A single item in the response array looks like this.

```json
{
  "id": 1,
  "title": "Java Fundamentals",
  "category": "Backend",
  "durationHours": 16
}
```

## Packages

Under it.academy.catalog, controller handles HTTP parameters, service applies search rules and repository holds six immutable records in memory. The model package contains internal data, including internalCost. The mapper converts it into the public CourseResponse in dto. The internal cost must stay private.

CourseServiceTest checks the matching rules. CourseControllerTest checks the public HTTP contract. Tests run without a separate server. The Maven Wrapper command is ./mvnw test on macOS and Linux or mvnw.cmd test on Windows.

# Agent Instructions

## Project context

- Read `README.md`, `pom.xml`, and the existing test suites (`CourseControllerTest` and `CourseServiceTest`) before making any change.
- Stack: Java 21, Spring Boot 3.5.13, Maven (`pom.xml`), with an in-memory course catalog in `CourseRepository` (no external database).

## Code style

- Follow `.editorconfig`, the project Code Style in `.idea/codeStyles/`, and the `CourseCatalog` inspection profile in `.idea/inspectionProfiles/`.
- Write all identifiers, filenames, branch names, and commit messages in English.
- Apply formatting or import cleanup only to the file explicitly requested; do not reformat unrelated files.

## Scope and data

- Keep responsibilities separated: `CourseController` handles HTTP parameters, `CourseService` performs title search, and `CourseMapper` maps public DTOs (`CourseResponse`).
- Never expose internal course costs in API responses or logs, and never include real credentials or personal data in code, tests, or examples.

## Changes and permissions

- Ask for confirmation before adding or changing dependencies, editing `pom.xml`, modifying `.gitignore` or Git rules, committing, pushing, or opening a Pull Request.
- Keep personal IntelliJ files (such as `.idea/workspace.xml`, `.iml` files, and `target/`) untracked and outside Git commits.

## Verification

- Run the existing 10 tests (`mvn test` or IntelliJ Maven `test` lifecycle) before reporting completion; never claim tests passed based only on compilation.
- If tests cannot be executed, state the exact reason and command failure instead of assuming success.
- Review `git diff` and list every modified file with the reason for each change, confirming that search behavior and returned results are unchanged.

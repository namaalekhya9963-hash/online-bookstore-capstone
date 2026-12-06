# Online Bookstore Capstone

A beginner-friendly baseline Online Bookstore for the AI-driven SDLC capstone.

> Project status: baseline scaffold. This repository began without an existing bookstore implementation, so this is a Greenfield baseline followed by the planned Non-Fiction filter enhancement (Jira: EPMCDMETST-76607). It is not represented as a pre-existing Brownfield application.

## Technology
- Java 17
- Spring Boot 3.3.5
- Thymeleaf, HTML and CSS
- Maven
- H2 in-memory database
- JUnit 5
- Playwright UI tests

## Baseline features
- Home page, book catalogue and book details
- Fiction and Non-Fiction categories
- Search by book title or author
- Fiction-only filters: format, language, publication date and customer rating
- Sample book data loaded at startup

Non-Fiction-specific filters are intentionally not implemented in this baseline; they are the planned enhancement.

## Run the application
Prerequisites: Java 17 and Maven.

```bash
mvn spring-boot:run
```

Open http://localhost:8080

H2 console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:bookstoredb`
- User: `sa`
- Password: (blank)

## Run Java tests
```bash
mvn test
```

## Run Playwright UI tests
Prerequisites: Node.js and npm. Start the Spring Boot app in another terminal first.

```bash
cd ui-tests
npm install
npx playwright install
npm test
```

## Important project controls
No Git commit, push, merge or deployment is performed by generating this scaffold. Review the code and confirm it runs before integrating it into the shared repository.

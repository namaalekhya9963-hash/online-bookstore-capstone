# Online Bookstore Capstone

A beginner-friendly Online Bookstore for the AI-driven SDLC capstone.

> Project type: Brownfield enhancement. The repository started from an existing Online Bookstore application (home page, catalogue, book details, search and Fiction filtering). The Non-Fiction filter enhancement (Jira: EPMCDMETST-76607 – Add Non-Fiction Book Filters) was added on top of that application.

## Technology
- Java 17
- Spring Boot 3.3.5
- Thymeleaf, HTML and CSS
- Maven
- H2 in-memory database
- JUnit 5
- Playwright UI tests

## Starting application (existing Brownfield application)
The application already provided the following before the enhancement:
- Home page, book catalogue and book details
- Fiction and Non-Fiction categories
- Search by book title or author
- Fiction filters: format, language, publication date and customer rating
- Sample book data loaded at startup

## Enhancement: Non-Fiction book filters (EPMCDMETST-76607)
When the Non-Fiction category is selected, the catalogue shows a "Non-Fiction filters" section with four filter groups:
- Format: Hardcover, Paperback, Ebook, Audiobook
- Language: English, German, Spanish, French
- Publication date: Last 30 days, Last 6 months, Last year
- Customer rating: 4+ stars, 3+ stars

Filter behavior:
- Fiction category: the existing Fiction filters (same four groups) are unchanged and apply to Fiction books.
- Non-Fiction category: the four Non-Fiction filters apply to Non-Fiction books.
- All categories: the Fiction filters are shown and apply to Fiction books only; Non-Fiction books are not filtered, so they stay in the results.
- Selected filters combine with each other and with the title/author search using AND logic.

## Project structure

```text
pom.xml                         Maven build
package.json                    Playwright dependencies
playwright.config.ts            Playwright configuration
src/main/java/com/example/bookstore/
  OnlineBookstoreApplication.java
  config/                       Sample data loaded at startup
  controller/                   Home and book controllers
  model/                        Book, Category, BookFormat, BookLanguage
  repository/                   Book repository
  service/                      Search and filter logic (BookService)
src/main/resources/
  application.properties
  static/css/styles.css
  templates/                    Thymeleaf pages (home, books, book-details)
src/test/java/com/example/bookstore/
  OnlineBookstoreApplicationTests.java
  service/BookServiceTest.java  Java unit tests
tests/smoke.spec.ts             Playwright UI tests
```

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
mvn clean test
```

## Run Playwright UI tests

Prerequisites: Node.js and npm. Start the Spring Boot application in another terminal first.

From the project root:

```bash
npm install
npx playwright install chromium
npx playwright test
```

To generate and view the HTML report:

```bash
npx playwright test --reporter=html
npx playwright show-report
```

Playwright test files are stored in the root-level `tests/` directory.

## Important project controls

No Git commit, push, merge or deployment is performed without human approval. Review the code and confirm that it runs before integrating it into the shared repository.
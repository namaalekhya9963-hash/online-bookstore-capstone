package com.example.bookstore.service;

import com.example.bookstore.model.*;
import com.example.bookstore.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookServiceTest {
    private BookService service;

    @BeforeEach
    void setUp() {
        LocalDate today = LocalDate.now();
        BookRepository repository = Mockito.mock(BookRepository.class);
        Mockito.when(repository.findAll()).thenReturn(List.of(
            book("F-Paperback-En", Category.FICTION, BookFormat.PAPERBACK, BookLanguage.ENGLISH, today.minusDays(20), "4.5"),
            book("F-Ebook-En", Category.FICTION, BookFormat.EBOOK, BookLanguage.ENGLISH, today.minusMonths(4), "4.2"),
            book("F-Hardcover-Fr", Category.FICTION, BookFormat.HARDCOVER, BookLanguage.FRENCH, today.minusYears(2), "3.7"),
            book("N-Hardcover-En", Category.NON_FICTION, BookFormat.HARDCOVER, BookLanguage.ENGLISH, today.minusMonths(3), "4.6"),
            book("N-Paperback-De", Category.NON_FICTION, BookFormat.PAPERBACK, BookLanguage.GERMAN, today.minusDays(12), "4.1"),
            book("N-Ebook-Es", Category.NON_FICTION, BookFormat.EBOOK, BookLanguage.SPANISH, today.minusMonths(8), "3.5"),
            book("N-Audio-Fr", Category.NON_FICTION, BookFormat.AUDIOBOOK, BookLanguage.FRENCH, today.minusYears(2), "2.8"),
            book("N-Paperback-En", Category.NON_FICTION, BookFormat.PAPERBACK, BookLanguage.ENGLISH, today.minusDays(20), "3.2"),
            book("N-OnCutoff", Category.NON_FICTION, BookFormat.EBOOK, BookLanguage.ENGLISH, today.minusDays(30), "4.0")
        ));
        service = new BookService(repository);
    }

    private static Book book(String title, Category category, BookFormat format, BookLanguage language,
                             LocalDate published, String rating) {
        return new Book(title, "Author", category, format, language, published,
            new BigDecimal(rating), "Description", new BigDecimal("10.00"));
    }

    private List<String> titles(Category category, BookFormat format, BookLanguage language,
                                String published, Integer rating) {
        return service.search(null, category, format, language, published, rating)
            .stream().map(Book::getTitle).sorted().toList();
    }

    @Test
    void nonFictionFormatFilter() {
        assertEquals(List.of("N-Ebook-Es", "N-OnCutoff"),
            titles(Category.NON_FICTION, BookFormat.EBOOK, null, null, null));
    }

    @Test
    void nonFictionLanguageFilter() {
        assertEquals(List.of("N-Paperback-De"),
            titles(Category.NON_FICTION, null, BookLanguage.GERMAN, null, null));
    }

    @Test
    void nonFictionPublicationDateFilters() {
        assertEquals(List.of("N-OnCutoff", "N-Paperback-De", "N-Paperback-En"),
            titles(Category.NON_FICTION, null, null, "LAST_30_DAYS", null));
        assertEquals(List.of("N-Hardcover-En", "N-OnCutoff", "N-Paperback-De", "N-Paperback-En"),
            titles(Category.NON_FICTION, null, null, "LAST_6_MONTHS", null));
        assertEquals(List.of("N-Ebook-Es", "N-Hardcover-En", "N-OnCutoff", "N-Paperback-De", "N-Paperback-En"),
            titles(Category.NON_FICTION, null, null, "LAST_YEAR", null));
    }

    @Test
    void nonFictionRatingFilters() {
        assertEquals(List.of("N-Hardcover-En", "N-OnCutoff", "N-Paperback-De"),
            titles(Category.NON_FICTION, null, null, null, 4));
        assertEquals(List.of("N-Ebook-Es", "N-Hardcover-En", "N-OnCutoff", "N-Paperback-De", "N-Paperback-En"),
            titles(Category.NON_FICTION, null, null, null, 3));
    }

    @Test
    void nonFictionFiltersCombineWithAnd() {
        assertEquals(List.of("N-Paperback-En"),
            titles(Category.NON_FICTION, BookFormat.PAPERBACK, BookLanguage.ENGLISH, null, null));
        assertEquals(List.of("N-Paperback-En"),
            titles(Category.NON_FICTION, BookFormat.PAPERBACK, BookLanguage.ENGLISH, "LAST_30_DAYS", 3));
        assertEquals(List.of(),
            titles(Category.NON_FICTION, BookFormat.AUDIOBOOK, BookLanguage.ENGLISH, null, null));
    }

    @Test
    void nonFictionWithoutFiltersReturnsAllNonFiction() {
        assertEquals(6, titles(Category.NON_FICTION, null, null, null, null).size());
    }

    @Test
    void fictionFilteringIsUnchanged() {
        assertEquals(List.of("F-Ebook-En"), titles(Category.FICTION, BookFormat.EBOOK, null, null, null));
        assertEquals(List.of("F-Hardcover-Fr"), titles(Category.FICTION, null, BookLanguage.FRENCH, null, null));
        assertEquals(List.of("F-Paperback-En"), titles(Category.FICTION, null, null, "LAST_30_DAYS", null));
        assertEquals(List.of("F-Ebook-En", "F-Paperback-En"), titles(Category.FICTION, null, null, null, 4));
    }

    @Test
    void allCategoriesFiltersFictionOnlyAndLeavesNonFictionUnfiltered() {
        assertEquals(
            List.of("F-Ebook-En", "N-Audio-Fr", "N-Ebook-Es", "N-Hardcover-En", "N-OnCutoff",
                    "N-Paperback-De", "N-Paperback-En"),
            titles(null, BookFormat.EBOOK, null, null, null));
        assertEquals(
            List.of("F-Hardcover-Fr", "N-Audio-Fr", "N-Ebook-Es", "N-Hardcover-En", "N-OnCutoff",
                    "N-Paperback-De", "N-Paperback-En"),
            titles(null, null, BookLanguage.FRENCH, null, null));
    }
}

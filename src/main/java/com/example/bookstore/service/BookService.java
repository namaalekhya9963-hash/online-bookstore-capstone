package com.example.bookstore.service;

import com.example.bookstore.model.*;
import com.example.bookstore.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class BookService {
    private final BookRepository repository;
    public BookService(BookRepository repository) { this.repository = repository; }

    public List<Book> search(String query, Category category, BookFormat format,
                             BookLanguage language, String published, Integer rating) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        LocalDate today = LocalDate.now();
        LocalDate cutoff = switch (published == null ? "" : published) {
            case "LAST_30_DAYS" -> today.minusDays(30);
            case "LAST_6_MONTHS" -> today.minusMonths(6);
            case "LAST_YEAR" -> today.minusYears(1);
            default -> null;
        };
        return repository.findAll().stream()
            .filter(b -> category == null || b.getCategory() == category)
            .filter(b -> q.isEmpty() || b.getTitle().toLowerCase(Locale.ROOT).contains(q)
                    || b.getAuthor().toLowerCase(Locale.ROOT).contains(q))
            // Extra filters apply to Fiction books, and to Non-Fiction books only when Non-Fiction is selected.
            .filter(b -> !extraFiltersApply(b, category) || format == null || b.getFormat() == format)
            .filter(b -> !extraFiltersApply(b, category) || language == null || b.getLanguage() == language)
            .filter(b -> !extraFiltersApply(b, category) || cutoff == null || !b.getPublicationDate().isBefore(cutoff))
            .filter(b -> !extraFiltersApply(b, category) || rating == null
                    || b.getAverageRating().doubleValue() >= rating)
            .toList();
    }

    private boolean extraFiltersApply(Book book, Category selectedCategory) {
        return book.getCategory() == Category.FICTION
            || (book.getCategory() == Category.NON_FICTION && selectedCategory == Category.NON_FICTION);
    }
    public Book findById(Long id) { return repository.findById(id).orElseThrow(); }
}

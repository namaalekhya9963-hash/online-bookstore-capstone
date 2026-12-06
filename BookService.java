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
            // Additional filters intentionally apply to Fiction only in this baseline.
            .filter(b -> b.getCategory() != Category.FICTION || format == null || b.getFormat() == format)
            .filter(b -> b.getCategory() != Category.FICTION || language == null || b.getLanguage() == language)
            .filter(b -> b.getCategory() != Category.FICTION || cutoff == null || !b.getPublicationDate().isBefore(cutoff))
            .filter(b -> b.getCategory() != Category.FICTION || rating == null
                    || b.getAverageRating().doubleValue() >= rating)
            .toList();
    }
    public Book findById(Long id) { return repository.findById(id).orElseThrow(); }
}

package com.example.bookstore.controller;

import com.example.bookstore.model.*;
import com.example.bookstore.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;

@Controller
public class BookController {
    private final BookService service;
    public BookController(BookService service) { this.service = service; }

    @GetMapping("/books")
    public String books(@RequestParam(required=false) String q,
                        @RequestParam(required=false) Category category,
                        @RequestParam(required=false) BookFormat format,
                        @RequestParam(required=false) BookLanguage language,
                        @RequestParam(required=false) String published,
                        @RequestParam(required=false) Integer rating,
                        Model model) {
        model.addAttribute("books", service.search(q, category, format, language, published, rating));
        model.addAttribute("q", q);
        model.addAttribute("category", category);
        model.addAttribute("formats", Arrays.asList(BookFormat.values()));
        model.addAttribute("languages", Arrays.asList(BookLanguage.values()));
        model.addAttribute("format", format);
        model.addAttribute("language", language);
        model.addAttribute("published", published);
        model.addAttribute("rating", rating);
        return "books";
    }

    @GetMapping("/books/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.findById(id));
        return "book-details";
    }
}

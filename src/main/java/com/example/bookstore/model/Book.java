package com.example.bookstore.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    @Enumerated(EnumType.STRING) private Category category;
    @Enumerated(EnumType.STRING) private BookFormat format;
    @Enumerated(EnumType.STRING) private BookLanguage language;
    private LocalDate publicationDate;
    private BigDecimal averageRating;
    @Column(length = 2000) private String description;
    private BigDecimal price;

    protected Book() {}
    public Book(String title, String author, Category category, BookFormat format,
                BookLanguage language, LocalDate publicationDate, BigDecimal averageRating,
                String description, BigDecimal price) {
        this.title=title; this.author=author; this.category=category; this.format=format;
        this.language=language; this.publicationDate=publicationDate; this.averageRating=averageRating;
        this.description=description; this.price=price;
    }
    public Long getId(){return id;}
    public String getTitle(){return title;}
    public String getAuthor(){return author;}
    public Category getCategory(){return category;}
    public BookFormat getFormat(){return format;}
    public BookLanguage getLanguage(){return language;}
    public LocalDate getPublicationDate(){return publicationDate;}
    public BigDecimal getAverageRating(){return averageRating;}
    public String getDescription(){return description;}
    public BigDecimal getPrice(){return price;}
}

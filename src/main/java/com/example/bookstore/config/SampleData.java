package com.example.bookstore.config;

import com.example.bookstore.model.*;
import com.example.bookstore.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class SampleData {
    @Bean CommandLineRunner loadBooks(BookRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.save(new Book("The Silent Garden","Mira Stone",Category.FICTION,BookFormat.PAPERBACK,BookLanguage.ENGLISH,LocalDate.now().minusDays(20),new BigDecimal("4.5"),"A mystery unfolds in a quiet town.",new BigDecimal("14.99")));
            repository.save(new Book("River of Stars","Arun Wells",Category.FICTION,BookFormat.EBOOK,BookLanguage.ENGLISH,LocalDate.now().minusMonths(4),new BigDecimal("4.2"),"An adventure beneath the night sky.",new BigDecimal("9.99")));
            repository.save(new Book("The Last Lighthouse","Nina Cole",Category.FICTION,BookFormat.HARDCOVER,BookLanguage.FRENCH,LocalDate.now().minusYears(2),new BigDecimal("3.7"),"A family story by the sea.",new BigDecimal("19.99")));
            repository.save(new Book("A Short History of Maps","Daniel Reed",Category.NON_FICTION,BookFormat.HARDCOVER,BookLanguage.ENGLISH,LocalDate.now().minusMonths(3),new BigDecimal("4.6"),"How maps changed the world.",new BigDecimal("22.00")));
            repository.save(new Book("Everyday Science","Lena Park",Category.NON_FICTION,BookFormat.PAPERBACK,BookLanguage.GERMAN,LocalDate.now().minusDays(12),new BigDecimal("4.1"),"Science explained for curious readers.",new BigDecimal("16.50")));
            repository.save(new Book("Cooking the World","Sofia Marin",Category.NON_FICTION,BookFormat.EBOOK,BookLanguage.SPANISH,LocalDate.now().minusMonths(8),new BigDecimal("3.5"),"Home cooking traditions from many countries.",new BigDecimal("12.99")));
            repository.save(new Book("Voices of the Past","Henri Laurent",Category.NON_FICTION,BookFormat.AUDIOBOOK,BookLanguage.FRENCH,LocalDate.now().minusYears(2),new BigDecimal("2.8"),"Oral histories narrated by those who lived them.",new BigDecimal("18.00")));
            repository.save(new Book("Money Made Simple","Priya Nair",Category.NON_FICTION,BookFormat.PAPERBACK,BookLanguage.ENGLISH,LocalDate.now().minusDays(20),new BigDecimal("3.2"),"A plain-language guide to personal finance.",new BigDecimal("13.50")));
        };
    }
}

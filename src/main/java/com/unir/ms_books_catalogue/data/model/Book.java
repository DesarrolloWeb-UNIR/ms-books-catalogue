package com.unir.ms_books_catalogue.data.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Data;

@Entity
@Data
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    private LocalDate publicationDate;

    private String category;

    @Column(unique = true)
    private String isbn;

    private Integer rating;

    private Boolean visible;

    // Nuevos campos
    private Double price;
    private Integer stock;
    private Integer pages;

    @Column(length = 500)
    private String imageUrl;

    @Column(length = 1000)
    private String description;
}
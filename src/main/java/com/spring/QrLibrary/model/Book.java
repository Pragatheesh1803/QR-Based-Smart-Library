package com.spring.QrLibrary.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String genre;
    private String language;
    @Column(name = "is_available")
    private boolean available;
    private String returnDays;

    public Book() {
    }

    public Book(
            String title,
            String author,
            String genre,
            String language,
            boolean available,
            String returnDays) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.language = language;
        this.available = available;
        this.returnDays = returnDays;
    }

}

package com.spring.QrLibrary.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="bookings")
@Data
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String title;
    private String author;
    private String genre;
    private String language;
    private String returnDate;
    private String status;

    public Booking() {}

    public Booking(
        String email,
        String title,
        String author,
        String genre,
        String language,
        String returnDate,
        String status
    ) {
        this.email = email;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.language = language;
        this.returnDate = returnDate;
        this.status = status;
    }

}

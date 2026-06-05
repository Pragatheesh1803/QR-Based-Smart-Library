package com.spring.QrLibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {
    private String email;
    private String title;
    private String author;
    private String genre;
    private String language;
    private String returnDate;
    private String status;
}

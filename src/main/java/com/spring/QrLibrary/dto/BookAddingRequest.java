package com.spring.QrLibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookAddingRequest {
    private String title;
    private String author;
    private String genre;
    private String language;
    private boolean available;
    private String returnDays;
}

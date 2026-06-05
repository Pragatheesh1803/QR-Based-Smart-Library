package com.spring.QrLibrary.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.QrLibrary.dto.BookAddingRequest;
import com.spring.QrLibrary.dto.EditBookRequest;
import com.spring.QrLibrary.model.Book;
import com.spring.QrLibrary.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    public BookRepository bookRepository;

    public Book adminAddBook(
            BookAddingRequest request) {
        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getGenre(),
                request.getLanguage(),
                true,
                request.getReturnDays());
        return bookRepository.save(book);
    }

    public List<Book> displayAllBooks() {
        return bookRepository.findAll();
    }

    public Book editdisplayBookDetails(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No Id Found"));
        return book;
    }

    public Book editBook(Long id, EditBookRequest request) {
        Book book = bookRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No id Found" + id));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setLanguage(request.getLanguage());
        book.setAvailable(request.isAvailable());

        return bookRepository.save(book);
    }

    public Book deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No id Found" + id));
        bookRepository.delete(book);
        return book;
    }
}

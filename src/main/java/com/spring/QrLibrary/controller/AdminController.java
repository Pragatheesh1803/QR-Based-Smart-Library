package com.spring.QrLibrary.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.QrLibrary.dto.AdminLoginRequest;
import com.spring.QrLibrary.dto.AdminLoginResponse;
import com.spring.QrLibrary.dto.BookAddingRequest;
import com.spring.QrLibrary.dto.EditBookRequest;
import com.spring.QrLibrary.model.Book;
import com.spring.QrLibrary.service.AdminService;
import com.spring.QrLibrary.service.BookService;
import com.spring.QrLibrary.service.BookingService;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    public AdminService adminService;

    @Autowired
    public BookService bookService;

    @Autowired
    public BookingService bookingService;

    @GetMapping("/login")
    public String adminLoginPage() {
        return "redirect:/admin-login.html";
    }

    @GetMapping("/home")
    public String adminHomePage() {
        return "redirect:/admin-home.html";
    }

    @GetMapping("/add-book")
    public String adminAddBookPage() {
        return "redirect:/add-book.html";
    }

    @GetMapping("/all-books")
    public String adminAllBooksPage() {
        return "redirect:/admin-all-books.html";
    }

    @GetMapping("/edit-page")
    public String editBookPage() {
        return "redirect:/admin-edit.html";
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> adminAllBooks() {
        return ResponseEntity.ok(bookService.displayAllBooks());
    }

    @GetMapping("/edit-book/{id}")
    public ResponseEntity<?> editBookdisplay(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.editdisplayBookDetails(id));
    }

    @GetMapping("/status")
    public String displayAllBookingsPage() {
        return "redirect:/admin-status.html";
    }

    @GetMapping("/all-booking")
    public ResponseEntity<?> displayAllBookings() {
        return ResponseEntity.ok(bookingService.displayAllBookingForAdmin());
    }

    @PostMapping("/login")
    public ResponseEntity<AdminLoginResponse> adminLogin(@RequestBody AdminLoginRequest request) {
        return ResponseEntity.ok(adminService.adminLogin(request));
    }

    @PostMapping("/add-book")
    public ResponseEntity<?> adminAddBook(@RequestBody BookAddingRequest request) {
        return ResponseEntity.ok(bookService.adminAddBook(request));
    }

    @PutMapping("/edit-book/{id}")
    public ResponseEntity<?> editBookDetails(
            @PathVariable Long id,
            @RequestBody EditBookRequest request) {
        return ResponseEntity.ok(bookService.editBook(id, request));
    }

    @DeleteMapping("/delete-book/{id}")
    public ResponseEntity<?> deleteBook(
            @PathVariable Long id) {
        return ResponseEntity.ok(bookService.deleteBook(id));
    }

}

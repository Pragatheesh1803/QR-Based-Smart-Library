package com.spring.QrLibrary.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.QrLibrary.dto.BookingRequest;
import com.spring.QrLibrary.dto.UserLoginRequest;
import com.spring.QrLibrary.dto.UserRegisterRequest;
import com.spring.QrLibrary.model.Book;
import com.spring.QrLibrary.model.Booking;
import com.spring.QrLibrary.repository.BookRepository;
import com.spring.QrLibrary.service.BookService;
import com.spring.QrLibrary.service.BookingService;
import com.spring.QrLibrary.service.UserService;
import com.spring.QrLibrary.utility.QRCodeGenerator;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@Controller
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    public UserService userService;

    @Autowired
    public BookService bookService;

    @Autowired
    public BookRepository bookRepository;

    @Autowired
    public BookingService bookingService;

    @GetMapping("/register")
    public String userRegisterPage() {
        return "redirect:/user-register.html";
    }

    @GetMapping("/login")
    public String userLoginPage() {
        return "redirect:/user-login.html";
    }

    @GetMapping("/home")
    public String homePage() {
        return "redirect:/user-home.html";
    }

    @GetMapping("/view-book")
    public String allBooksPage() {
        return "redirect:/user-view-book.html";
    }

    @GetMapping("/all-books")
    public ResponseEntity<List<Book>> allBooks() {
        return ResponseEntity.ok(bookService.displayAllBooks());
    }

    @GetMapping("/books/{id}/qr")
    public ResponseEntity<byte[]> downloadBookQR(@PathVariable Long id) {

        try {
            Book book = bookRepository.findById(id).orElseThrow(
                    () -> new RuntimeException("No id found" + id));

            if (book == null) {
                return ResponseEntity.notFound().build();
            }

            // Decide what you want inside QR
            String qrData = "Book ID: " + book.getId() +
                    "\nTitle: " + book.getTitle() +
                    "\nAuthor: " + book.getAuthor() +
                    "\nGenre: " + book.getGenre() +
                    "\nLanguage: " + book.getLanguage() +
                    "\nReturn Days: " + book.getReturnDays();

            byte[] qrImage = QRCodeGenerator.generateQRCode(qrData);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=book_" + id + "_qr.png")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(qrImage);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/scanner")
    public String scannerPage() {
        return "redirect:/user-scan.html";
    }

    @GetMapping("/status")
    public String statusPage() {
        return "redirect:/user-status.html";
    }

    @GetMapping("/all-booking")
    public ResponseEntity<?> displayAllStatus(HttpSession session) {
        return ResponseEntity.ok(bookingService.displayAllBooking(session));
    }

    @PostMapping("/register")
    public ResponseEntity<?> userRegister(@RequestBody UserRegisterRequest request) {
        return ResponseEntity.ok(userService.userRegister(request, request.getPassword()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody UserLoginRequest request, HttpSession session) {
        return ResponseEntity.ok(userService.loginAsUser(request, session));
    }

    @PostMapping("/bookings")
    public ResponseEntity<?> bookBookings(@RequestBody BookingRequest request, HttpSession session) {
        return ResponseEntity.ok(bookingService.bookingbooks(request, session));
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.returnBook(id));
    }
}

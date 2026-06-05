package com.spring.QrLibrary.service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.QrLibrary.dto.BookingRequest;
import com.spring.QrLibrary.model.Booking;
import com.spring.QrLibrary.model.User;
import com.spring.QrLibrary.repository.BookingRepository;
import com.spring.QrLibrary.repository.UserRepository;

@Service
public class BookingService {

    @Autowired
    public BookingRepository bookingRepository;

    @Autowired
    public UserRepository userRepository;

    public Booking bookingbooks(BookingRequest request, HttpSession session) {
        String email = (String) session.getAttribute("user_email");
        User user = userRepository.findByEmail(email);
        request.setEmail(user.getEmail());
        request.setStatus("Booked !");
        Booking saveBooking = new Booking(
                request.getEmail(),
                request.getTitle(),
                request.getAuthor(),
                request.getGenre(),
                request.getLanguage(),
                request.getReturnDate(),
                request.getStatus());

        bookingRepository.save(saveBooking);
        return saveBooking;
    }

    public List<Booking> displayAllBooking(HttpSession session) {
        String email = (String) session.getAttribute("user_email");
        User user = userRepository.findByEmail(email);
        return bookingRepository.findByEmail(user.getEmail());
    }

    public Booking returnBook(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No id Found"));
        booking.setStatus("Returened !");
        return bookingRepository.save(booking);
    }

    public List<Booking> displayAllBookingForAdmin() {
        return bookingRepository.findAll();
    }
}

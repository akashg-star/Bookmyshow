package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping("/book")
    public Booking book(@RequestBody BookingRequest request) {
        return bookingService.bookSeats(request.getShowId(), request.getSeatNumbers(), request.getUserName(), request.getMovieId());
    }

    public static class BookingRequest {
        private Long showId;
        private Long movieId;
        private java.util.List<String> seatNumbers;
        private String userName;

        public Long getShowId() { return showId; }
        public void setShowId(Long showId) { this.showId = showId; }
        public Long getMovieId() { return movieId; }
        public void setMovieId(Long movieId) { this.movieId = movieId; }
        public java.util.List<String> getSeatNumbers() { return seatNumbers; }
        public void setSeatNumbers(java.util.List<String> seatNumbers) { this.seatNumbers = seatNumbers; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
    }
}

package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.model.Seat;
import com.example.bookmyshow.repository.BookingRepository;
import com.example.bookmyshow.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    public BookingService(SeatRepository seatRepository, BookingRepository bookingRepository) {
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking bookSeats(Long showId, List<String> seatNumbers, String userName, Long movieId) {
        List<Seat> seatsToBook = new ArrayList<>();
        for (String sn : seatNumbers) {
            Seat seat = seatRepository.findAll()
                    .stream()
                    .filter(s -> s.getShow().getId().equals(showId) && s.getSeatNumber().equalsIgnoreCase(sn))
                    .findFirst().orElse(null);
            if (seat == null) {
                throw new RuntimeException("Seat " + sn + " not found for show " + showId);
            }
            if (seat.isReserved()) {
                throw new RuntimeException("Seat " + sn + " is already reserved");
            }
            seat.setReserved(true);
            seatsToBook.add(seat);
        }
        seatRepository.saveAll(seatsToBook);

        Booking booking = new Booking();
        booking.setUserName(userName);
        booking.setBookingTime(LocalDateTime.now());
        booking.setSeats(seatsToBook);
        booking.setShowId(showId);
        booking.setMovieId(movieId);

        return bookingRepository.save(booking);
    }
}

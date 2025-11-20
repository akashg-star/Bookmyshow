package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Seat;
import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.repository.SeatRepository;
import com.example.bookmyshow.repository.ShowRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowRepository showRepo;
    private final SeatRepository seatRepo;

    public ShowController(ShowRepository showRepo, SeatRepository seatRepo) {
        this.showRepo = showRepo;
        this.seatRepo = seatRepo;
    }

    @PostMapping("/movie/{movieId}")
    public Show addShow(@PathVariable Long movieId, @RequestBody Show show) {
        Show saved = showRepo.save(show);

        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            Seat s = new Seat();
            s.setSeatNumber("A" + i);
            s.setReserved(false);
            s.setShow(saved);
            seats.add(s);
        }
        seatRepo.saveAll(seats);
        saved.setSeats(seats);
        return saved;
    }

    @GetMapping("/movie/{movieId}")
    public List<Show> getShowsByMovie(@PathVariable Long movieId) {
        return showRepo.findByMovieId(movieId);
    }

    @GetMapping("/{showId}/seats")
    public List<Seat> getSeats(@PathVariable Long showId) {
        return seatRepo.findByShowId(showId);
    }
}

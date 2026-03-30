package az.ticketproject.moviereservationsystem.controller;

import az.ticketproject.moviereservationsystem.dto.MovieCreateRequest;
import az.ticketproject.moviereservationsystem.dto.MovieResponse;
import az.ticketproject.moviereservationsystem.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    @ResponseStatus(CREATED)
    public MovieResponse createMovie(@RequestBody MovieCreateRequest request) {
        return movieService.createMovie(request);
    }

    @GetMapping
    public List<MovieResponse> getAllMovies() {
        return movieService.getAllMovies();
    }
}
package az.ticketproject.moviereservationsystem.service;

import az.ticketproject.moviereservationsystem.dto.MovieCreateRequest;
import az.ticketproject.moviereservationsystem.dto.MovieResponse;
import az.ticketproject.moviereservationsystem.entity.Movie;
import az.ticketproject.moviereservationsystem.mapper.MovieMapper;
import az.ticketproject.moviereservationsystem.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    public MovieResponse createMovie(MovieCreateRequest movie) {
        Movie entity = movieMapper.toEntity(movie);
        entity.setAvailableSeats(movie.getTotalSeats());
        Movie savedMovie = movieRepository.save(entity);
        return movieMapper.toDto(savedMovie);
    }

    public List<MovieResponse> getAllMovies() {
        List<Movie> all = movieRepository.findAll();
        return movieMapper.toDtoList(all);
    }
}

package az.ticketproject.moviereservationsystem.mapper;

import az.ticketproject.moviereservationsystem.dto.MovieCreateRequest;
import az.ticketproject.moviereservationsystem.dto.MovieResponse;
import az.ticketproject.moviereservationsystem.entity.Movie;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    MovieResponse toDto(Movie movie);

    Movie toEntity(MovieCreateRequest request);

    List<MovieResponse> toDtoList(List<Movie> movie);
}

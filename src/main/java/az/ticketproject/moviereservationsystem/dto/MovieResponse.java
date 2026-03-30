package az.ticketproject.moviereservationsystem.dto;

import lombok.Data;

@Data
public class MovieResponse {
    Long id;
    String title;
    String genre;
    Integer totalSeats;
}

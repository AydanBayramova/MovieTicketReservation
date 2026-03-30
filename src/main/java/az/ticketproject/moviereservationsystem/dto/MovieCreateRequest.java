package az.ticketproject.moviereservationsystem.dto;

import lombok.Data;

@Data
public class MovieCreateRequest {
    String title;
    String genre;
    Integer totalSeats;
}

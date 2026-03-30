package az.ticketproject.moviereservationsystem.dto;

import lombok.Data;

@Data
public class ReservationRequest {
    Long userId;
    Long movieId;
}

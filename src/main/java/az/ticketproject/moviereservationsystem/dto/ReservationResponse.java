package az.ticketproject.moviereservationsystem.dto;

import az.ticketproject.moviereservationsystem.enums.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationResponse {
    Long id;
    String userName;
    String movieTitle;
    Status status;
    LocalDateTime createdAt;
}

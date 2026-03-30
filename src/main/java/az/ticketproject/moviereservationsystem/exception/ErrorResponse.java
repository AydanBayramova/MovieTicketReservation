package az.ticketproject.moviereservationsystem.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String message,
        String details
) {}

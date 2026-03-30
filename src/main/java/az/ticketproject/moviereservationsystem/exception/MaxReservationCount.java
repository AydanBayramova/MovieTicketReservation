package az.ticketproject.moviereservationsystem.exception;

public class MaxReservationCount extends RuntimeException {
    public MaxReservationCount(String message) {
        super(message);
    }
}

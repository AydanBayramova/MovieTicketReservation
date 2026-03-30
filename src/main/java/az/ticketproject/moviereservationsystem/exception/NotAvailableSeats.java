package az.ticketproject.moviereservationsystem.exception;

public class NotAvailableSeats extends RuntimeException{
    public NotAvailableSeats(String message) {
        super(message);
    }
}

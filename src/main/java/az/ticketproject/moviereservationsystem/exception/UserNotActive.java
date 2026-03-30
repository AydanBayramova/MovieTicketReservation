package az.ticketproject.moviereservationsystem.exception;

public class UserNotActive extends RuntimeException{
    public UserNotActive(String message) {
        super(message);
    }
}

package az.ticketproject.moviereservationsystem.dto;

import az.ticketproject.moviereservationsystem.enums.Role;
import lombok.Data;

@Data
public class UserResponse {
    Long id;
    String name;
    Role role;
    boolean active;
}

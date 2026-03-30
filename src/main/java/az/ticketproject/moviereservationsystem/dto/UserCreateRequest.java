package az.ticketproject.moviereservationsystem.dto;

import az.ticketproject.moviereservationsystem.enums.Role;
import lombok.Data;

@Data
public class UserCreateRequest {
    private String name;
    private Role role;
}

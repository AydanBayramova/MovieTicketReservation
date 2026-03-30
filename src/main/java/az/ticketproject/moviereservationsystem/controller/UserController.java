package az.ticketproject.moviereservationsystem.controller;

import az.ticketproject.moviereservationsystem.dto.UserCreateRequest;
import az.ticketproject.moviereservationsystem.dto.UserResponse;
import az.ticketproject.moviereservationsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(CREATED)
    public UserResponse createUser(@RequestBody UserCreateRequest request) {
        return userService.userCreate(request);
    }

    @PatchMapping("/{id}/status")
    public UserResponse toggleStatus(@PathVariable Long id, @RequestParam boolean active) {
        return userService.toggleUserStatus(id, active);
    }
}

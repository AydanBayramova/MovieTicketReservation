package az.ticketproject.moviereservationsystem.controller;

import az.ticketproject.moviereservationsystem.dto.ReservationRequest;
import az.ticketproject.moviereservationsystem.dto.ReservationResponse;
import az.ticketproject.moviereservationsystem.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    @ResponseStatus(CREATED)
    public ReservationResponse createReservation(@RequestBody ReservationRequest request) {
        return reservationService.createReservation(request);
    }


    @PostMapping("/{id}/approve")
    public ReservationResponse approveReservation(@PathVariable Long id, @RequestParam Long adminId) {
        return reservationService.approveReservation(id, adminId);
    }
}
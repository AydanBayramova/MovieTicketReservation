package az.ticketproject.moviereservationsystem.service;

import az.ticketproject.moviereservationsystem.dto.ReservationRequest;
import az.ticketproject.moviereservationsystem.dto.ReservationResponse;
import az.ticketproject.moviereservationsystem.entity.Movie;
import az.ticketproject.moviereservationsystem.entity.Reservation;
import az.ticketproject.moviereservationsystem.entity.User;
import az.ticketproject.moviereservationsystem.enums.Role;
import az.ticketproject.moviereservationsystem.enums.Status;
import az.ticketproject.moviereservationsystem.exception.*;
import az.ticketproject.moviereservationsystem.mapper.MovieMapper;
import az.ticketproject.moviereservationsystem.mapper.ReservationMapper;
import az.ticketproject.moviereservationsystem.repository.MovieRepository;
import az.ticketproject.moviereservationsystem.repository.ReservationRepository;
import az.ticketproject.moviereservationsystem.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import static az.ticketproject.moviereservationsystem.enums.Status.APPROVED;

@Service
public class ReservationService {
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(MovieRepository movieRepository, UserRepository userRepository, ReservationRepository reservationRepository, MovieMapper movieMapper, ReservationMapper reservationMapper) {
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
        this.reservationRepository = reservationRepository;

        this.reservationMapper = reservationMapper;
    }
    public ReservationResponse createReservation(ReservationRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new UserNotFoundException("User id not found"));
        if (!user.isActive()) {
            throw new UserNotActive("User not active");
        }
        Movie movie = movieRepository.findById(request.getMovieId()).orElseThrow(() -> new MovieNotFoundException("Movie not found"));
        if (movie.getAvailableSeats() <= 0) {
            throw new NotAvailableSeats("Not enough available seats");
        }
        int countReservation = reservationRepository.countByUserIdAndStatus(user.getId(), APPROVED);
        if (countReservation >= 5) {
            throw new MaxReservationCount("You cant reservation because you reach your max reservation count ");
        }
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setMovie(movie);
        reservation.setStatus(Status.PENDING);
        Reservation save = reservationRepository.save(reservation);
        return reservationMapper.toDto(save);

    }

    public ReservationResponse approveReservation(Long reservationId,Long adminId) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotFoundException("Admin can not find"));

        if (!admin.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Cannot approved because this process can be done only by admin!");
        }
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(()
                -> new RuntimeException("Reservation not fount"));
        reservation.setStatus(APPROVED);
        reservation.setApprovedAt(LocalDateTime.now());
        Movie movie = reservation.getMovie();
        if (movie.getAvailableSeats() <= 0) {
            throw new NotAvailableSeats("There is not enough place!");
        }
        int newSeats = movie.getAvailableSeats() - 1;
        movie.setAvailableSeats(newSeats);
        movieRepository.save(movie);
        Reservation save = reservationRepository.save(reservation);
        return reservationMapper.toDto(save);
    }
}

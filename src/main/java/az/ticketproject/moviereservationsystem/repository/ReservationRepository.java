package az.ticketproject.moviereservationsystem.repository;

import az.ticketproject.moviereservationsystem.entity.Movie;
import az.ticketproject.moviereservationsystem.entity.Reservation;
import az.ticketproject.moviereservationsystem.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    int countByUserIdAndStatus(Long id, Status status);

    void deleteByStatusAndCreatedAtBefore(Status status, LocalDateTime time);
}

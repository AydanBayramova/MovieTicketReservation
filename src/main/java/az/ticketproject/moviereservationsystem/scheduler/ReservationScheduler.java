package az.ticketproject.moviereservationsystem.scheduler;

import az.ticketproject.moviereservationsystem.repository.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static az.ticketproject.moviereservationsystem.enums.Status.PENDING;

@Slf4j
@Component
public class ReservationScheduler {
    private final ReservationRepository reservationRepository;

    public ReservationScheduler(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Scheduled(fixedRate = 600000)
    public void deleteExpiredPendingReservations() {
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

        log.info("Scheduler starting work and deleted data that status is Pending and over 1 hour...");

        reservationRepository.deleteByStatusAndCreatedAtBefore(PENDING, oneHourAgo);

        log.info("Deleted Finished");
    }

}

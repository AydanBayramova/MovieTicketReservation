package az.ticketproject.moviereservationsystem.repository;

import az.ticketproject.moviereservationsystem.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {
}

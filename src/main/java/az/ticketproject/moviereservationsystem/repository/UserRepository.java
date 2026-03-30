package az.ticketproject.moviereservationsystem.repository;

import az.ticketproject.moviereservationsystem.entity.Movie;
import az.ticketproject.moviereservationsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}

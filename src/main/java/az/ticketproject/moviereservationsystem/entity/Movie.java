package az.ticketproject.moviereservationsystem.entity;

import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    private String genre;

    private Integer totalSeats;

    private Integer availableSeats;

    private LocalDateTime createdAt=LocalDateTime.now();
}

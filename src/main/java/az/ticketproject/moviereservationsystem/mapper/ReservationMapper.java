package az.ticketproject.moviereservationsystem.mapper;

import az.ticketproject.moviereservationsystem.dto.ReservationResponse;
import az.ticketproject.moviereservationsystem.entity.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "user.name", target = "userName")
    @Mapping(source = "movie.title", target = "movieTitle")
    ReservationResponse toDto(Reservation reservation);
}
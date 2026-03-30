package az.ticketproject.moviereservationsystem.mapper;

import az.ticketproject.moviereservationsystem.dto.UserCreateRequest;
import az.ticketproject.moviereservationsystem.dto.UserResponse;
import az.ticketproject.moviereservationsystem.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toDto(User user);

    User toEntity(UserCreateRequest request);
}
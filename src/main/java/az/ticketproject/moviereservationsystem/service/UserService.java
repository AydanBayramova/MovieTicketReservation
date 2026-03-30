package az.ticketproject.moviereservationsystem.service;

import az.ticketproject.moviereservationsystem.dto.UserCreateRequest;
import az.ticketproject.moviereservationsystem.dto.UserResponse;
import az.ticketproject.moviereservationsystem.entity.User;
import az.ticketproject.moviereservationsystem.exception.UserNotFoundException;
import az.ticketproject.moviereservationsystem.mapper.UserMapper;
import az.ticketproject.moviereservationsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse userCreate(UserCreateRequest userCreateRequest) {
        User entity = userMapper.toEntity(userCreateRequest);
        User save = userRepository.save(entity);
        return userMapper.toDto(save);

    }

    public UserResponse toggleUserStatus(Long userId, boolean status) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User id not found with id" + userId));
        user.setActive(status);
        User save = userRepository.save(user);
        return userMapper.toDto(save);
    }

}

package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.UserService;
import m3.module3.config.exception.BadRequestException;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.CreateUserRequest;
import m3.module3.dto.request.UpdateUserRequest;
import m3.module3.dto.response.UserResponse;
import m3.module3.entity.Enum.Role;
import m3.module3.entity.Users;
import m3.module3.mapper.UserMapper;
import m3.module3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<UserResponse> getAllUsers(String role) {

        List<Users> users;

        if (role != null) {

            users = userRepository.findByRole(
                    Role.valueOf(role.toUpperCase())
            );

        } else {

            users = userRepository.findAll();
        }

        return users.stream()
                .map(user -> UserResponse.builder()
                        .userId(user.getUserId())
                        .fullName(user.getFullName())
                        .email(user.getEmail())
                        .role(user.getRole().name())
                        .build())
                .toList();

    }


    @Override
    public UserResponse getUserById(Integer userId) {

        Users user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return UserResponse.builder()
                .userId(user.getUserId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();

    }


    @Override
    public UserResponse createUser(CreateUserRequest request) {

        boolean exists =
                userRepository.existsByEmail(request.getEmail());

        if (exists) {
            throw new RuntimeException("Email already exists");
        }

        Users user = new Users();

        user.setFullName(request.getFullName());

        user.setEmail(request.getEmail());

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(
                Role.valueOf(request.getRole().toUpperCase())
        );

        Users savedUser = userRepository.save(user);

        return UserResponse.builder()
                .userId(savedUser.getUserId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .build();
    }


    @Override
    public UserResponse updateUser(
            Integer userId,
            UpdateUserRequest request
    ) {

        Users user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setFullName(request.getFullName());

        user.setEmail(request.getEmail());

        user.setRole(
                Role.valueOf(request.getRole().toUpperCase())
        );

        Users updatedUser = userRepository.save(user);

        return UserResponse.builder()
                .userId(updatedUser.getUserId())
                .fullName(updatedUser.getFullName())
                .email(updatedUser.getEmail())
                .role(updatedUser.getRole().name())
                .build();

    }


    @Override
    public UserResponse updateUserStatus(int userId, Boolean isActive)
    {
        Users user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy user"));

        user.setIsActive(isActive);

        userRepository.save(user);

        return userMapper.toResponse(user);
    }


    @Override
    public UserResponse updateUserRole(int userId, Role role)
    {
        Users user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy user"));

        if (user.getRole() == Role.ADMIN)
        {
            throw new BadRequestException(
                    "Không thể thay đổi quyền của ADMIN khác"
            );
        }

        user.setRole(role);

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUser(int userId)
    {
        Users user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy user"));

        if (user.getRole() == Role.ADMIN)
        {
            throw new BadRequestException(
                    "Không thể xoá ADMIN khác"
            );
        }

        userRepository.delete(user);
    }
}

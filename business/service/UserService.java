package m3.module3.business.service;

import m3.module3.dto.request.CreateUserRequest;
import m3.module3.dto.request.UpdateUserRequest;
import m3.module3.dto.response.UserResponse;
import m3.module3.entity.Enum.Role;

import java.util.List;

public interface UserService
{
    List<UserResponse> getAllUsers(String role);
    UserResponse getUserById(Integer userId);
    UserResponse createUser(CreateUserRequest request);
    UserResponse updateUser(Integer userId, UpdateUserRequest request);
    UserResponse updateUserStatus(int userId, Boolean isActive);
    UserResponse updateUserRole(int userId, Role role);
    void deleteUser(int userId);
}


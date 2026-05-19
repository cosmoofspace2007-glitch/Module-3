package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.UserService;
import m3.module3.dto.request.CreateUserRequest;
import m3.module3.dto.request.UpdateUserRequest;
import m3.module3.dto.request.UpdateUserRoleRequest;
import m3.module3.dto.request.UpdateUserStatusRequest;
import m3.module3.dto.response.ApiResponse;
import m3.module3.dto.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponse> getAllUsers(
            @RequestParam(required = false)
            String role
    ) {

        return userService.getAllUsers(role);
    }

    @GetMapping("/{userId}")
    public UserResponse getUserById(
            @PathVariable Integer userId
    ) {

        return userService.getUserById(userId);
    }

    @PostMapping
    public UserResponse createUser(
            @Valid @RequestBody CreateUserRequest request
    ) {

        return userService.createUser(request);
    }

    @PutMapping("/{userId}")
    public UserResponse updateUser(
            @PathVariable Integer userId,
            @Valid @RequestBody UpdateUserRequest request
    ) {

        return userService.updateUser(userId, request);
    }

    @PutMapping("/{user_id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserStatus(
            @PathVariable("user_id") int userId,
            @Valid @RequestBody UpdateUserStatusRequest request
    )
    {
        UserResponse response =
                userService.updateUserStatus(
                        userId,
                        request.getIsActive()
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PutMapping("/{user_id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserRole(
            @PathVariable("user_id") int userId,
            @Valid @RequestBody UpdateUserRoleRequest request
    )
    {
        UserResponse response =
                userService.updateUserRole(
                        userId,
                        request.getRole()
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }


    @DeleteMapping("/{user_id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable("user_id") int userId
    )
    {
        userService.deleteUser(userId);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("Xóa người dùng thành công")
                        .result(null)
                        .build()
        );
    }
}

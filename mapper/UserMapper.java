package m3.module3.mapper;

import m3.module3.dto.response.UserResponse;
import m3.module3.entity.Users;
import org.springframework.stereotype.Component;

@Component
public class UserMapper
{
    public UserResponse toResponse(Users user)
    {
        return UserResponse.builder()
                .userId(user.getUserId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .isActive(user.getIsActive())
                .build();
    }
}

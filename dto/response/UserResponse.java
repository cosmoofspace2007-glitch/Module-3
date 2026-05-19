package m3.module3.dto.response;

import lombok.*;

@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private Integer userId;

    private String fullName;

    private String email;

    private String role;

    private Boolean isActive;
}
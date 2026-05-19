package m3.module3.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserProfileResponse {

    private Integer userId;

    private String fullName;

    private String email;

    private String role;
}

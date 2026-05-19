package m3.module3.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import m3.module3.entity.Enum.Role;

@Getter
@Setter
public class UpdateUserRoleRequest
{
    @NotNull
    private Role role;
}

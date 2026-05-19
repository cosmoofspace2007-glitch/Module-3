package m3.module3.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserStatusRequest
{
    @NotNull
    private Boolean isActive;
}

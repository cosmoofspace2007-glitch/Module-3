package m3.module3.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMentorRequest
{
    @NotNull
    private Integer userId;

    private String department;

    private String academicRank;
}

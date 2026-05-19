package m3.module3.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateStudentRequest
{
    @NotNull
    private Integer userId;

    @NotBlank
    private String studentCode;

    private String major;

    private String classname;

    private LocalDate dateOfBirth;

    private String address;
}
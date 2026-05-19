package m3.module3.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateStudentRequest
{
    private String major;

    private String classname;

    private LocalDate dateOfBirth;

    private String address;
}

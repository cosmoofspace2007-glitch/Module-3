package m3.module3.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class StudentResponse
{
    private int studentId;

    private String studentCode;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String major;

    private String classname;

    private LocalDate dateOfBirth;

    private String address;

    private Boolean isActive;
}
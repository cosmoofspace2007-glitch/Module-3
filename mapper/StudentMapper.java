package m3.module3.mapper;

import m3.module3.dto.response.StudentResponse;
import m3.module3.entity.Students;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper
{
    public StudentResponse toResponse(
            Students student
    )
    {
        return StudentResponse.builder()
                .studentId(student.getStudentId())
                .studentCode(student.getStudentCode())
                .fullName(student.getUser().getFullName())
                .email(student.getUser().getEmail())
                .phoneNumber(student.getUser().getPhoneNumber())
                .major(student.getMajor())
                .classname(student.getClassname())
                .dateOfBirth(student.getDateOfBirth())
                .address(student.getAddress())
                .isActive(student.getUser().getIsActive())
                .build();
    }
}
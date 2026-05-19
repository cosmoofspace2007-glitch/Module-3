package m3.module3.mapper;

import m3.module3.dto.response.MentorResponse;
import m3.module3.entity.Mentors;
import org.springframework.stereotype.Component;

@Component
public class MentorMapper
{
    public MentorResponse toResponse(Mentors mentor)
    {
        return MentorResponse.builder()
                .mentorId(mentor.getMentorId())
                .fullName(mentor.getUser().getFullName())
                .email(mentor.getUser().getEmail())
                .phoneNumber(mentor.getUser().getPhoneNumber())
                .department(mentor.getDepartment())
                .academicRank(mentor.getAcademicRank())
                .isActive(mentor.getUser().getIsActive())
                .build();
    }
}
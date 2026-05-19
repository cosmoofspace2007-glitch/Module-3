package m3.module3.business.service;

import m3.module3.dto.request.CreateMentorRequest;
import m3.module3.dto.request.UpdateMentorRequest;
import m3.module3.dto.response.MentorResponse;
import org.springframework.security.core.Authentication;


import java.util.List;

public interface MentorService {
    List<MentorResponse> getAllMentors();
    MentorResponse getMentorById(int mentorId, Authentication authentication);
    MentorResponse createMentor(CreateMentorRequest request);
    MentorResponse updateMentor(int mentorId, UpdateMentorRequest request, Authentication authentication);
}

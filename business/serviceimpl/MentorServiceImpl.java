package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.MentorService;
import m3.module3.config.exception.BadRequestException;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.CreateMentorRequest;
import m3.module3.dto.request.UpdateMentorRequest;
import m3.module3.dto.response.MentorResponse;
import m3.module3.entity.Enum.Role;
import m3.module3.entity.Mentors;
import m3.module3.entity.Users;
import m3.module3.mapper.MentorMapper;
import m3.module3.repository.MentorRepository;
import m3.module3.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MentorServiceImpl implements MentorService
{
    private final MentorRepository mentorRepository;
    private final MentorMapper mentorMapper;
    private final UserRepository userRepository;

    @Override
    public List<MentorResponse> getAllMentors()
    {
        List<Mentors> mentors =
                mentorRepository.findAll();

        return mentors.stream()
                .map(mentorMapper::toResponse)
                .toList();
    }


    @Override
    public MentorResponse getMentorById(int mentorId, Authentication authentication)
    {
        String username = authentication.getName();

        Users currentUser = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy user"
                        ));

        Mentors mentor = mentorRepository
                .findById(mentorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy mentor"
                        ));

        if (currentUser.getRole() == Role.MENTOR && mentor.getUser().getUserId() != currentUser.getUserId())
        {
            throw new BadRequestException("Bạn chỉ được xem thông tin của mình");
        }
        return mentorMapper.toResponse(mentor);
    }


    @Override
    public MentorResponse createMentor(
            CreateMentorRequest request
    )
    {
        Users user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy user"));

        if (user.getRole() != Role.MENTOR)
        {
            throw new BadRequestException("User không có role MENTOR");
        }

        if (user.getMentor() != null)
        {
            throw new BadRequestException(
                    "User đã có thông tin mentor"
            );
        }

        Mentors mentor = new Mentors();

        mentor.setUser(user);

        mentor.setDepartment(request.getDepartment());
        mentor.setAcademicRank(request.getAcademicRank());
        mentor.setCreatedAt(LocalDateTime.now());
        mentor.setUpdatedAt(LocalDateTime.now());

        Mentors savedMentor = mentorRepository.save(mentor);

        return mentorMapper.toResponse(savedMentor);
    }


    @Override
    public MentorResponse updateMentor(int mentorId, UpdateMentorRequest request, Authentication authentication)
    {
        String username = authentication.getName();

        Users currentUser = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy user"
                        ));

        Mentors mentor = mentorRepository
                .findById(mentorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy mentor"
                        ));

        if (
                currentUser.getRole() == Role.MENTOR && mentor.getUser().getUserId() != currentUser.getUserId()
        )
        {
            throw new BadRequestException("Bạn chỉ được cập nhật thông tin của mình");
        }

        mentor.setDepartment(request.getDepartment());
        mentor.setAcademicRank(request.getAcademicRank());
        mentor.setUpdatedAt(LocalDateTime.now());

        Mentors updatedMentor = mentorRepository.save(mentor);

        return mentorMapper.toResponse(updatedMentor);
    }
}

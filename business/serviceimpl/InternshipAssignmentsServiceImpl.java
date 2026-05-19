package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.InternshipAssignmentsService;
import m3.module3.dto.request.InternshipAssignmentCreateRequest;
import m3.module3.dto.request.UpdateAssignmentStatusRequest;
import m3.module3.dto.response.InternshipAssignmentResponse;
import m3.module3.entity.Enum.AssignmentStatus;
import m3.module3.entity.InternshipAssignments;
import m3.module3.entity.InternshipPhases;
import m3.module3.entity.Mentors;
import m3.module3.entity.Students;
import m3.module3.mapper.InternshipAssignmentMapper;
import m3.module3.repository.InternshipAssignmentsRepository;
import m3.module3.repository.InternshipPhaseRepository;
import m3.module3.repository.MentorRepository;
import m3.module3.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipAssignmentsServiceImpl implements InternshipAssignmentsService {

    private final InternshipAssignmentsRepository internshipAssignmentsRepository;
    private final StudentRepository studentsRepository;
    private final MentorRepository mentorsRepository;
    private final InternshipPhaseRepository internshipPhasesRepository;
    private final InternshipAssignmentMapper internshipAssignmentMapper;

    @Override
    public List<InternshipAssignmentResponse> getAssignments(String role, Integer userId)
    {
        List<InternshipAssignments> assignments;
        switch (role.toUpperCase()) {

            case "ADMIN":
                assignments = internshipAssignmentsRepository.findAll();
                break;

            case "MENTOR":
                assignments = internshipAssignmentsRepository.findByMentor_MentorId(userId);
                break;

            case "STUDENT":
                assignments = internshipAssignmentsRepository.findByStudent_StudentId(userId);
                break;

            default:
                throw new RuntimeException("Invalid role");
        }

        return assignments.stream()
                .map(internshipAssignmentMapper::toRespone)
                .toList();
    }


    @Override
    public InternshipAssignmentResponse getAssignmentById(Integer assignmentId, String role, Integer userId)
    {
        InternshipAssignments assignment;
        switch (role.toUpperCase()) {

            case "ADMIN":
                assignment = internshipAssignmentsRepository
                        .findById(assignmentId)
                        .orElseThrow(() -> new RuntimeException("Assignment not found"));
                break;

            case "MENTOR":
                assignment = internshipAssignmentsRepository
                        .findByAssignmentIdAndMentor_MentorId(assignmentId, userId)
                        .orElseThrow(() -> new RuntimeException("Assignment not found or access denied"));
                break;

            case "STUDENT":
                assignment = internshipAssignmentsRepository
                        .findByAssignmentIdAndStudent_StudentId(assignmentId, userId)
                        .orElseThrow(() -> new RuntimeException("Assignment not found or access denied"));
                break;

            default:
                throw new RuntimeException("Invalid role");
        }

        return internshipAssignmentMapper.toRespone(assignment);
    }


    @Override
    public InternshipAssignmentResponse createAssignment(InternshipAssignmentCreateRequest request)
    {
        boolean exists = internshipAssignmentsRepository
                        .existsByStudent_StudentIdAndInternshipPhase_PhaseId(request.getStudentId(), request.getPhaseId());

        if (exists)
        {
            throw new RuntimeException("Student already assigned in this phase");
        }

        Students student = studentsRepository
                .findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Mentors mentor = mentorsRepository
                .findById(request.getMentorId())
                .orElseThrow(() -> new RuntimeException("Mentor not found"));

        InternshipPhases phase = internshipPhasesRepository
                        .findById(request.getPhaseId())
                        .orElseThrow(() -> new RuntimeException("Internship phase not found"));

        InternshipAssignments assignment = new InternshipAssignments();

        assignment.setStudent(student);
        assignment.setMentor(mentor);
        assignment.setInternshipPhase(phase);
        assignment.setAssignedDate(LocalDateTime.now());
        assignment.setStatus(AssignmentStatus.PENDING);
        assignment.setCreatedAt(LocalDateTime.now());
        assignment.setUpdatedAt(LocalDateTime.now());
        InternshipAssignments savedAssignment = internshipAssignmentsRepository.save(assignment);

        return InternshipAssignmentResponse.builder()

                .assignmentId(savedAssignment.getAssignmentId())

                .studentId(savedAssignment.getStudent().getStudentId())

                .studentName(savedAssignment.getStudent().getUser().getFullName())

                .mentorId(savedAssignment.getMentor().getMentorId())

                .mentorName(savedAssignment.getMentor().getUser().getFullName())

                .phaseId(savedAssignment.getInternshipPhase().getPhaseId())

                .phaseName(savedAssignment.getInternshipPhase().getPhaseName())

                .status(savedAssignment.getStatus())

                .createdAt(savedAssignment.getCreatedAt())

                .updatedAt(savedAssignment.getUpdatedAt())

                .build();
    }


    @Override
    public InternshipAssignmentResponse updateAssignmentStatus(Integer assignmentId, UpdateAssignmentStatusRequest request)
    {
        InternshipAssignments assignment = internshipAssignmentsRepository
                        .findById(assignmentId)
                        .orElseThrow(() -> new RuntimeException("Assignment not found"));

        assignment.setStatus(request.getStatus());
        assignment.setUpdatedAt(LocalDateTime.now());
        InternshipAssignments updatedAssignment = internshipAssignmentsRepository.save(assignment);

        return internshipAssignmentMapper.toRespone(updatedAssignment);
    }
}

package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.StudentService;
import m3.module3.config.exception.BadRequestException;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.CreateStudentRequest;
import m3.module3.dto.request.UpdateStudentRequest;
import m3.module3.dto.response.StudentResponse;
import m3.module3.entity.Enum.Role;
import m3.module3.entity.Students;
import m3.module3.entity.Users;
import m3.module3.mapper.StudentMapper;
import m3.module3.repository.StudentRepository;
import m3.module3.repository.UserRepository;
import org.springframework.security.core.Authentication;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService
{
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentResponse> getAllStudents(
           Authentication  authentication
    )
    {
        String username = authentication.getName();

        Users currentUser = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy user"));

        List<Students> students;

        if (currentUser.getRole() == Role.ADMIN)
        {
            students = studentRepository.findAll();
        }

        else if (currentUser.getRole() == Role.MENTOR)
        {
            students =
                    studentRepository.findByMentor_User_UserId(
                            currentUser.getUserId()
                    );
        }

        else
        {
            throw new BadRequestException("Không có quyền truy cập");
        }

        return students.stream()
                .map(studentMapper::toResponse)
                .toList();
    }


    @Override
    public StudentResponse getStudentById(
            int studentId,
            Authentication authentication
    )
    {
        String username = authentication.getName();

        Users currentUser = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy user"
                        ));

        Students student = studentRepository
                .findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy sinh viên"
                        ));

        if (currentUser.getRole() == Role.ADMIN)
        {
            return studentMapper.toResponse(student);
        }

        if (currentUser.getRole() == Role.MENTOR)
        {
            if (
                    student.getMentor()
                            .getUser()
                            .getUserId()
                            != currentUser.getUserId()
            )
            {
                throw new BadRequestException(
                        "Bạn không có quyền xem sinh viên này"
                );
            }

            return studentMapper.toResponse(student);
        }

        if (currentUser.getRole() == Role.STUDENT)
        {
            if (
                    student.getUser().getUserId()
                            != currentUser.getUserId()
            )
            {
                throw new BadRequestException(
                        "Bạn chỉ được xem thông tin của chính mình"
                );
            }

            return studentMapper.toResponse(student);
        }

        throw new BadRequestException(
                "Không có quyền truy cập"
        );
    }


    @Override
    public StudentResponse createStudent(
            CreateStudentRequest request
    )
    {
        Users user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy user"
                        ));

        if (user.getRole() != Role.STUDENT)
        {
            throw new BadRequestException(
                    "User không có role STUDENT"
            );
        }

        if (user.getStudent() != null)
        {
            throw new BadRequestException(
                    "User đã có thông tin sinh viên"
            );
        }

        Students student = new Students();

        student.setUser(user);

        student.setStudentCode(request.getStudentCode());
        student.setMajor(request.getMajor());
        student.setClassname(request.getClassname());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setAddress(request.getAddress());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Students savedStudent = studentRepository.save(student);

        return studentMapper.toResponse(savedStudent);
    }


    @Override
    public StudentResponse updateStudent(
            int studentId,
            UpdateStudentRequest request,
            Authentication authentication
    )
    {
        String username = authentication.getName();

        Users currentUser = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy user"
                        ));

        Students student = studentRepository
                .findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy sinh viên"
                        ));
        if (
                currentUser.getRole() == Role.STUDENT
                        &&
                        student.getUser().getUserId()
                                != currentUser.getUserId()
        )
        {
            throw new BadRequestException(
                    "Bạn chỉ được cập nhật thông tin của mình"
            );
        }

        student.setMajor(request.getMajor());
        student.setClassname(request.getClassname());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setAddress(request.getAddress());
        student.setUpdatedAt(LocalDateTime.now());

        Students updatedStudent = studentRepository.save(student);

        return studentMapper.toResponse(updatedStudent);
    }
}

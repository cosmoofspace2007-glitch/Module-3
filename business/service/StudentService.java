package m3.module3.business.service;

import m3.module3.dto.request.CreateStudentRequest;
import m3.module3.dto.request.UpdateStudentRequest;
import m3.module3.dto.response.StudentResponse;
import org.springframework.security.core.Authentication;


import java.util.List;

public interface StudentService {
    List<StudentResponse> getAllStudents(Authentication authentication);
    StudentResponse getStudentById(int studentId, Authentication authentication);
    StudentResponse createStudent(CreateStudentRequest request);
    StudentResponse updateStudent(int studentId, UpdateStudentRequest request, Authentication authentication);
}

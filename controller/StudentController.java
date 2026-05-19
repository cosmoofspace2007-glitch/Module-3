package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.StudentService;
import m3.module3.dto.request.CreateStudentRequest;
import m3.module3.dto.request.UpdateStudentRequest;
import m3.module3.dto.response.ApiResponse;
import m3.module3.dto.response.StudentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController
{
    private final StudentService studentService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR')")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents(
            Authentication authentication
    )
    {
        List<StudentResponse> response =
                studentService.getAllStudents(authentication);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }


    @GetMapping("/{student_id}")
    @PreAuthorize(
            "hasAnyRole('ADMIN', 'MENTOR', 'STUDENT')"
    )
    public ResponseEntity<ApiResponse<StudentResponse>>
    getStudentById(
            @PathVariable("student_id") int studentId,
            Authentication authentication
    )
    {
        StudentResponse response =
                studentService.getStudentById(
                        studentId,
                        authentication
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StudentResponse>>
    createStudent(
            @Valid
            @RequestBody
            CreateStudentRequest request
    )
    {
        StudentResponse response =
                studentService.createStudent(request);

        return ResponseEntity.status(201)
                .body(ApiResponse.success(response));
    }


    @PutMapping("/{student_id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public ResponseEntity<ApiResponse<StudentResponse>>
    updateStudent(
            @PathVariable("student_id") int studentId,
            @Valid
            @RequestBody
            UpdateStudentRequest request,
            Authentication authentication
    )
    {
        StudentResponse response = studentService.updateStudent
                (
                        studentId,
                        request,
                        authentication
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }
}
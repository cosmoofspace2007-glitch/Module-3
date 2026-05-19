package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.InternshipAssignmentsService;
import m3.module3.dto.request.InternshipAssignmentCreateRequest;
import m3.module3.dto.request.UpdateAssignmentStatusRequest;
import m3.module3.dto.response.InternshipAssignmentResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship_assignments")
@RequiredArgsConstructor
public class InternshipAssignmentsController {

    private final InternshipAssignmentsService internshipAssignmentsService;

    @GetMapping
    public ResponseEntity<List<InternshipAssignmentResponse>>
    getAssignments(@RequestParam("role") String role,
                   @RequestParam(value = "user_id", required = false) Integer userId)
    {
        return ResponseEntity.ok(internshipAssignmentsService.getAssignments(role, userId));
    }


    @GetMapping("/{assignment_id}")
    public ResponseEntity<InternshipAssignmentResponse>
    getAssignmentById(@PathVariable("assignment_id") Integer assignmentId,
                      @RequestParam("role") String role,
                      @RequestParam(value = "user_id", required = false) Integer userId)
    {
        return ResponseEntity.ok(internshipAssignmentsService.getAssignmentById(assignmentId, role, userId));
    }


    @PostMapping
    public ResponseEntity<InternshipAssignmentResponse>
    createAssignment(@Valid @RequestBody InternshipAssignmentCreateRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(internshipAssignmentsService.createAssignment(request));
    }


    @PutMapping("/{assignment_id}/status")
    public ResponseEntity<InternshipAssignmentResponse>
    updateAssignmentStatus(@PathVariable("assignment_id") Integer assignmentId,
                           @Valid @RequestBody UpdateAssignmentStatusRequest request)
    {
        return ResponseEntity.ok(internshipAssignmentsService.updateAssignmentStatus(assignmentId, request));
    }
}


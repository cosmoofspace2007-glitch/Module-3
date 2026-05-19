package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.InternshipPhaseService;
import m3.module3.dto.request.CreateInternshipPhaseRequest;
import m3.module3.dto.request.UpdateInternshipPhaseRequest;
import m3.module3.dto.response.ApiResponse;
import m3.module3.dto.response.InternshipPhaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internship_phases")
@RequiredArgsConstructor
public class InternshipPhaseController
{
    private final InternshipPhaseService internshipPhaseService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'STUDENT')")
    public ResponseEntity<ApiResponse<List<InternshipPhaseResponse>>> getAllInternshipPhases()
    {
        List<InternshipPhaseResponse> response = internshipPhaseService.getAllInternshipPhases();

        return ResponseEntity.ok(ApiResponse.success(response));
    }


    @GetMapping("/{phase_id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'STUDENT')")
    public ResponseEntity<ApiResponse<InternshipPhaseResponse>> getInternshipPhaseById(
            @PathVariable("phase_id")
            Integer phaseId
    )
    {
        InternshipPhaseResponse response = internshipPhaseService.getInternshipPhaseById(phaseId);

        return ResponseEntity.ok(ApiResponse.success(response));
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<InternshipPhaseResponse>> createInternshipPhase(
            @Valid
            @RequestBody
            CreateInternshipPhaseRequest request
    )
    {
        InternshipPhaseResponse response = internshipPhaseService.createInternshipPhase(request);

        return ResponseEntity.status(201)
                .body(ApiResponse.success(response));
    }


    @PutMapping("/{phase_id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<InternshipPhaseResponse>> updateInternshipPhase(@PathVariable("phase_id") Integer phaseId,
            @Valid
            @RequestBody
            UpdateInternshipPhaseRequest request
    )
    {
        InternshipPhaseResponse response = internshipPhaseService
                        .updateInternshipPhase(phaseId, request);

        return ResponseEntity.ok(ApiResponse.success(response));
    }


    @DeleteMapping("/{phase_id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteInternshipPhase(@PathVariable("phase_id") Integer phaseId)
    {
        internshipPhaseService.deleteInternshipPhase(phaseId);

        return ResponseEntity.ok(
                ApiResponse.success("Xóa giai đoạn thực tập thành công")
        );
    }
}

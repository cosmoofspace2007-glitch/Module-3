package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.AssessmentResultsService;
import m3.module3.dto.request.AssessmentResultCreateRequest;
import m3.module3.dto.request.AssessmentResultUpdateRequest;
import m3.module3.dto.response.AssessmentResultResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessment_results")
@RequiredArgsConstructor
public class AssessmentResultsController {

    private final AssessmentResultsService assessmentResultsService;

    @GetMapping
    public ResponseEntity<List<AssessmentResultResponse>>
    getAssessmentResults(@RequestParam("role") String role,
                         @RequestParam(value = "user_id", required = false) Integer userId,
                         @RequestParam(value = "assignment_id", required = false) Integer assignmentId)
    {
        return ResponseEntity.ok(assessmentResultsService.getAssessmentResults(role, userId, assignmentId));
    }


    @PostMapping
    public ResponseEntity<AssessmentResultResponse>
    createAssessmentResult(@Valid @RequestBody AssessmentResultCreateRequest request)
    {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(assessmentResultsService.createAssessmentResult(request));
    }


    @PutMapping("/{result_id}")
    public ResponseEntity<AssessmentResultResponse>
    updateAssessmentResult(@PathVariable("result_id") Integer resultId,
                           @Valid
                           @RequestBody AssessmentResultUpdateRequest request)
    {

        return ResponseEntity.ok(assessmentResultsService.updateAssessmentResult(resultId, request));
    }
}
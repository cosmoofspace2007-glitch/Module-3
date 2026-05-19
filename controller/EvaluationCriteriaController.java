package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.EvaluationCriteriaService;
import m3.module3.dto.request.EvaluationCriteriaCreateRequest;
import m3.module3.dto.request.EvaluationCriteriaUpdateRequest;
import m3.module3.dto.response.EvaluationCriteriaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluation_criteria")
@RequiredArgsConstructor
public class EvaluationCriteriaController {

    private final EvaluationCriteriaService evaluationCriteriaService;

    @GetMapping
    public ResponseEntity<List<EvaluationCriteriaResponse>> getAllCriteria() {

        List<EvaluationCriteriaResponse> response = evaluationCriteriaService.getAllCriteria();

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{criterion_id}")
    public ResponseEntity<EvaluationCriteriaResponse> getCriteriaById(
            @PathVariable("criterion_id") Integer criterionId
    ) {

        EvaluationCriteriaResponse response = evaluationCriteriaService.getCriteriaById(criterionId);

        return ResponseEntity.ok(response);
    }


    @PostMapping
    public ResponseEntity<EvaluationCriteriaResponse> createCriteria(
            @Valid
            @RequestBody
            EvaluationCriteriaCreateRequest request
    )
    {

        EvaluationCriteriaResponse response = evaluationCriteriaService.createCriteria(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/{criterion_id}")
    public ResponseEntity<EvaluationCriteriaResponse> updateCriteria(
            @PathVariable("criterion_id") Integer criterionId,
            @Valid
            @RequestBody
            EvaluationCriteriaUpdateRequest request
    ) {

        EvaluationCriteriaResponse response = evaluationCriteriaService.updateCriteria(
                        criterionId,
                        request
                );
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{criterion_id}")
    public ResponseEntity<String> deleteCriteria(
            @PathVariable("criterion_id") Integer criterionId
    ) {

        evaluationCriteriaService.deleteCriteria(criterionId);

        return ResponseEntity.ok(
                "Evaluation criteria deleted successfully"
        );
    }
}
package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.RoundCriteriaService;
import m3.module3.dto.request.RoundCriteriaCreateRequest;
import m3.module3.dto.request.RoundCriteriaUpdateRequest;
import m3.module3.dto.response.ApiResponse;
import m3.module3.dto.response.RoundCriteriaDetailResponse;
import m3.module3.dto.response.RoundCriteriaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/round_criteria")
@RequiredArgsConstructor
public class RoundCriteriaController {

    private final RoundCriteriaService roundCriteriaService;

    @GetMapping
    public ResponseEntity<List<RoundCriteriaResponse>> getRoundCriteriaByRoundId(
            @RequestParam("round_id") Integer roundId
    ) {

        return ResponseEntity.ok(
                roundCriteriaService.getRoundCriteriaByRoundId(roundId)
        );
    }

    @GetMapping("/{round_criterion_id}")
    public ResponseEntity<RoundCriteriaDetailResponse> getRoundCriteriaById(
            @PathVariable("round_criterion_id") Integer roundCriteriaId
    ) {

        return ResponseEntity.ok(
                roundCriteriaService.getRoundCriteriaById(roundCriteriaId)
        );
    }


    @PostMapping
    public ResponseEntity<RoundCriteriaResponse> createRoundCriteria(
            @Valid @RequestBody RoundCriteriaCreateRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(roundCriteriaService.createRoundCriteria(request));
    }


    @PutMapping("/{round_criterion_id}")
    public ResponseEntity<RoundCriteriaResponse> updateRoundCriteria(
            @PathVariable("round_criterion_id") Integer roundCriteriaId,
            @Valid @RequestBody RoundCriteriaUpdateRequest request
    ) {

        return ResponseEntity.ok(
                roundCriteriaService.updateRoundCriteria(
                        roundCriteriaId,
                        request
                )
        );
    }


    @DeleteMapping("/{round_criterion_id}")
    public ResponseEntity<ApiResponse> deleteRoundCriteria(
            @PathVariable("round_criterion_id") Integer roundCriteriaId
    ) {

        roundCriteriaService.deleteRoundCriteria(roundCriteriaId);

        return ResponseEntity.ok(
                 ApiResponse.success("Round criterion deleted successfully")
        );
    }

}

package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.AssessmentRoundsService;
import m3.module3.dto.request.AssessmentRoundUpdateRequest;
import m3.module3.dto.request.AssessmentRoundsCreateRequest;
import m3.module3.dto.response.AssessmentRoundsResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessment_rounds")
@RequiredArgsConstructor
public class AssessmentRoundsController {

    private final AssessmentRoundsService assessmentRoundsService;

    @GetMapping
    public ResponseEntity<List<AssessmentRoundsResponse>> getAllRounds(@RequestParam(required = false) Integer phase_id)
    {
        List<AssessmentRoundsResponse> response = assessmentRoundsService.getAllRounds(phase_id);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{round_id}")
    public ResponseEntity<AssessmentRoundsResponse> getRoundById(@PathVariable("round_id") Integer roundId)
    {
        AssessmentRoundsResponse response = assessmentRoundsService.getRoundById(roundId);

        return ResponseEntity.ok(response);
    }


    @PostMapping
    public ResponseEntity<AssessmentRoundsResponse> createRound(@Valid @RequestBody AssessmentRoundsCreateRequest request)
    {

        AssessmentRoundsResponse response = assessmentRoundsService.createRound(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/{round_id}")
    public ResponseEntity<AssessmentRoundsResponse> updateRound
    (@PathVariable("round_id") Integer roundId, @Valid @RequestBody AssessmentRoundUpdateRequest request)
    {

        AssessmentRoundsResponse response = assessmentRoundsService.updateRound(roundId, request);

        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{round_id}")
    public ResponseEntity<Void> deleteRound(@PathVariable("round_id") Integer roundId)
    {

        assessmentRoundsService.deleteRound(roundId);

        return ResponseEntity.noContent().build();
    }
}
package m3.module3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.MentorService;
import m3.module3.dto.request.CreateMentorRequest;
import m3.module3.dto.request.UpdateMentorRequest;
import m3.module3.dto.response.ApiResponse;
import m3.module3.dto.response.MentorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
@RequiredArgsConstructor
public class MentorController
{
    private final MentorService mentorService;

    @GetMapping
    @PreAuthorize(
            "hasAnyRole('ADMIN', 'STUDENT')"
    )
    public ResponseEntity<ApiResponse<List<MentorResponse>>>
    getAllMentors()
    {
        List<MentorResponse> response =
                mentorService.getAllMentors();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }


    @GetMapping("/{mentor_id}")
    @PreAuthorize(
            "hasAnyRole('ADMIN', 'MENTOR', 'STUDENT')"
    )
    public ResponseEntity<ApiResponse<MentorResponse>>
    getMentorById
            (@PathVariable("mentor_id") int mentorId,
                  Authentication authentication
    )
    {
        MentorResponse response =
                mentorService.getMentorById(
                        mentorId,
                        authentication
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<MentorResponse>>
    createMentor(
            @Valid
            @RequestBody
            CreateMentorRequest request
    )
    {
        MentorResponse response =
                mentorService.createMentor(request);

        return ResponseEntity.status(201)
                .body(ApiResponse.success(response));
    }


    @PutMapping("/{mentor_id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR')")
    public ResponseEntity<ApiResponse<MentorResponse>>
    updateMentor(
            @PathVariable("mentor_id") int mentorId,
            @Valid
            @RequestBody
            UpdateMentorRequest request,
            Authentication authentication
    )
    {
        MentorResponse response = mentorService.updateMentor
                (
                        mentorId,
                        request,
                        authentication
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }
}

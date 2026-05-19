package m3.module3.mapper;

import m3.module3.dto.response.InternshipPhaseResponse;
import m3.module3.entity.InternshipPhases;
import org.springframework.stereotype.Component;

@Component
public class InternshipPhaseMapper
{
    public InternshipPhaseResponse toResponse(InternshipPhases phase)
    {
        return InternshipPhaseResponse.builder()
                .phaseId(phase.getPhaseId())
                .phaseName(phase.getPhaseName())
                .startDate(phase.getStartDate())
                .endDate(phase.getEndDate())
                .description(phase.getDescription())
                .createdAt(phase.getCreatedAt())
                .updatedAt(phase.getUpdatedAt())
                .build();
    }
}

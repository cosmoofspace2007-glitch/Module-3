package m3.module3.business.service;

import m3.module3.dto.request.CreateInternshipPhaseRequest;
import m3.module3.dto.request.UpdateInternshipPhaseRequest;
import m3.module3.dto.response.InternshipPhaseResponse;

import java.util.List;

public interface InternshipPhaseService
{
    List<InternshipPhaseResponse> getAllInternshipPhases();
    InternshipPhaseResponse getInternshipPhaseById(Integer phaseId);
    InternshipPhaseResponse createInternshipPhase(CreateInternshipPhaseRequest request);
    InternshipPhaseResponse updateInternshipPhase(Integer phaseId, UpdateInternshipPhaseRequest request);
    void deleteInternshipPhase(Integer phaseId);
}

package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.InternshipPhaseService;
import m3.module3.config.exception.BadRequestException;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.CreateInternshipPhaseRequest;
import m3.module3.dto.request.UpdateInternshipPhaseRequest;
import m3.module3.dto.response.InternshipPhaseResponse;
import m3.module3.entity.InternshipPhases;
import m3.module3.mapper.InternshipPhaseMapper;
import m3.module3.repository.InternshipPhaseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipPhaseServiceImpl implements InternshipPhaseService
{
    private final InternshipPhaseRepository internshipPhaseRepository;
    private final InternshipPhaseMapper internshipPhaseMapper;

    @Override
    public List<InternshipPhaseResponse> getAllInternshipPhases()
    {
        List<InternshipPhases> phases = internshipPhaseRepository.findAll();

        return phases
                .stream()
                .map(internshipPhaseMapper::toResponse)
                .toList();
    }


    @Override
    public InternshipPhaseResponse
    getInternshipPhaseById(Integer phaseId)
    {
        InternshipPhases phase = internshipPhaseRepository
                        .findById(phaseId)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập"));

        return internshipPhaseMapper.toResponse(phase);
    }


    @Override
    public InternshipPhaseResponse
    createInternshipPhase(CreateInternshipPhaseRequest request)
    {
        if (internshipPhaseRepository.existsByPhaseName(request.getPhaseName()))
        {
            throw new BadRequestException("Tên giai đoạn đã tồn tại");
        }

        if (request.getEndDate().isBefore(request.getStartDate()))
        {
            throw new BadRequestException("Ngày kết thúc phải sau ngày bắt đầu");
        }

        InternshipPhases phase = new InternshipPhases();

        phase.setPhaseName(request.getPhaseName());
        phase.setStartDate(request.getStartDate());
        phase.setEndDate(request.getEndDate());
        phase.setDescription(request.getDescription());
        phase.setCreatedAt(LocalDateTime.now());
        phase.setUpdatedAt(LocalDateTime.now());

        InternshipPhases savedPhase = internshipPhaseRepository.save(phase);

        return internshipPhaseMapper.toResponse(savedPhase);
    }


    @Override
    public InternshipPhaseResponse
    updateInternshipPhase(Integer phaseId, UpdateInternshipPhaseRequest request)
    {
        InternshipPhases phase = internshipPhaseRepository
                        .findById(phaseId)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập"));

        if (request.getPhaseName() != null && internshipPhaseRepository.existsByPhaseNameAndPhaseIdNot
                (
                request.getPhaseName(),
                phaseId
                )
        )
        {
            throw new BadRequestException("Tên giai đoạn đã tồn tại");
        }

        LocalDate startDate = request.getStartDate() != null
                        ? request.getStartDate()
                        : phase.getStartDate();

        LocalDate endDate = request.getEndDate() != null
                        ? request.getEndDate()
                        : phase.getEndDate();

        if (endDate.isBefore(startDate))
        {
            throw new BadRequestException("Ngày kết thúc phải sau ngày bắt đầu");
        }

        if (request.getPhaseName() != null)
        {
            phase.setPhaseName(request.getPhaseName());
        }

        if (request.getStartDate() != null)
        {
            phase.setStartDate(request.getStartDate());
        }

        if (request.getEndDate() != null)
        {
            phase.setEndDate(request.getEndDate());
        }

        if (request.getDescription() != null)
        {
            phase.setDescription(request.getDescription());
        }

        phase.setUpdatedAt(LocalDateTime.now());

        InternshipPhases updatedPhase = internshipPhaseRepository.save(phase);
        return internshipPhaseMapper.toResponse(updatedPhase);
    }


    @Override
    public void deleteInternshipPhase(Integer phaseId)
    {
        InternshipPhases phase = internshipPhaseRepository
                        .findById(phaseId)
                        .orElseThrow(()
                                -> new ResourceNotFoundException("Không tìm thấy giai đoạn thực tập")
                        );

        internshipPhaseRepository.delete(phase);
    }
}

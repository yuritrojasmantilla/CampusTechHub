package cp.campus.campusTechHub.service;

import cp.campus.campusTechHub.dto.EnrollmentResponse;
import cp.campus.campusTechHub.dto.ResourceRequest;
import cp.campus.campusTechHub.dto.ResourceResponse;
import cp.campus.campusTechHub.entity.Workshop;
import cp.campus.campusTechHub.entity.WorkshopResource;
import cp.campus.campusTechHub.entity.WorkshopStatus;
import cp.campus.campusTechHub.exceptions.BusinessRuleException;
import cp.campus.campusTechHub.exceptions.ResourceNotFoundException;
import cp.campus.campusTechHub.repository.WorkshopRepository;
import cp.campus.campusTechHub.repository.WorkshopResourceRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
@Transactional(readOnly = true)
public class WorkshopResourceService {

    private final WorkshopRepository workshopRepository;
    private final WorkshopResourceRepository workshopResourceRepository;

    public WorkshopResourceService(WorkshopRepository workshopRepository, WorkshopResourceRepository workshopResourceRepository) {
        this.workshopRepository = workshopRepository;
        this.workshopResourceRepository = workshopResourceRepository;
    }

    @Transactional
    public ResourceResponse addResource (Long workshopId, @NotNull @Valid ResourceRequest request){

        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el taller"));

        if (workshop.getStatus() == WorkshopStatus.CANCELLED){
            throw new BusinessRuleException("No existe el id del workshop seleccionado");
        }

        WorkshopResource workshopResource = new WorkshopResource(
                request.title(),
                request.resourceUrl(),
                workshop);

        WorkshopResource saved = workshopResourceRepository.save(workshopResource);

        return toResponse(saved);


    }

    public List<ResourceResponse> getResourcesByWorkshop(Long workshopId){

        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el taller"));

        return workshopResourceRepository.findByWorkshopId(workshopId)
                .stream()
                .map(this::toResponse)
                .toList();
    }



    private ResourceResponse toResponse(WorkshopResource workshop){
        return new ResourceResponse(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getResourceUrl(),
                workshop.getWorkshop().getId()
        );
    }



}

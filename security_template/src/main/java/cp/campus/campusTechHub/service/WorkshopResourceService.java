package cp.campus.campusTechHub.service;

import cp.campus.campusTechHub.dto.ResourceRequest;
import cp.campus.campusTechHub.dto.ResourceResponse;
import cp.campus.campusTechHub.dto.UserResponse;
import cp.campus.campusTechHub.entity.User;
import cp.campus.campusTechHub.entity.Workshop;
import cp.campus.campusTechHub.entity.WorkshopResource;
import cp.campus.campusTechHub.entity.WorkshopStatus;
import cp.campus.campusTechHub.exceptions.BusinessRuleException;
import cp.campus.campusTechHub.exceptions.ResourceNotFoundException;
import cp.campus.campusTechHub.repository.WorkshopRepository;
import cp.campus.campusTechHub.repository.WorkshopResourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static java.util.Arrays.stream;

@Service
@Transactional (readOnly = true)
public class WorkshopResourceService{
    private final WorkshopResourceRepository workshopResourceRepository;
    private final WorkshopRepository workshopRepository;

    public WorkshopResourceService(WorkshopResourceRepository workshopResourceRepository, WorkshopRepository workshopRepository) {
        this.workshopResourceRepository = workshopResourceRepository;
        this.workshopRepository = workshopRepository;
    }

    @Transactional
    public ResourceResponse addResource (Long workshopId, ResourceRequest request){
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop not found"));
        if (workshop.getStatus() == WorkshopStatus.CANCELLED){
            throw new BusinessRuleException("no se permite agregar material");
        }
        WorkshopResource workshopResource = new WorkshopResource(request.title(), request.resourceUrl(), workshop);
        WorkshopResource saved = workshopResourceRepository.save(workshopResource);
        return toResponse(saved);
    }

    @Transactional
    public List<ResourceResponse> getResourcesByWorkshop(Long workshopId){
        if (!workshopRepository.existsById(workshopId)) {
            throw new ResourceNotFoundException("Workshop not found");
        }
        List<WorkshopResource> ResourceResponse = workshopResourceRepository.findByWorkshopId(workshopId);
        return ResourceResponse.stream().map(this::toResponse).toList();
    }

    private ResourceResponse toResponse(WorkshopResource workshopResource){
        return new ResourceResponse(workshopResource.getId(),
                workshopResource.getTitle(),
                workshopResource.getResourceUrl(),
                workshopResource.getWorkshop().getId());
    }

}

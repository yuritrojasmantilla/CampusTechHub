package cp.campus.campusTechHub.service;

import cp.campus.campusTechHub.dto.WorkshopRequest;
import cp.campus.campusTechHub.dto.WorkshopResponse;
import cp.campus.campusTechHub.entity.Workshop;
import cp.campus.campusTechHub.repository.WorkshopRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
@Transactional(readOnly = true)
public class WorkshopService {

    private final WorkshopRepository workshopRepository;

    public WorkshopService(WorkshopRepository workshopRepository){
        this.workshopRepository = workshopRepository;
    }

    @Transactional
    public WorkshopResponse create(@NotNull @Valid WorkshopRequest request){
        Workshop workshop = new Workshop(
                request.title().strip(),
                request.description().strip(),
                request.mentor().strip(),
                request.category().strip(),
                request.dateTime(),
                request.maxCapacity());

        Workshop saved = workshopRepository.save(workshop);

        return toResponse(saved);

    }

    public List<WorkshopResponse> findAll(){
        return workshopRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    private WorkshopResponse toResponse(Workshop workshop){
        return new WorkshopResponse(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getDescription(),
                workshop.getMentor(),
                workshop.getCategory(),
                workshop.getDateTime(),
                workshop.getMaxCapacity(),
                workshop.getStatus(),
                0,
                workshop.getMaxCapacity()
        );
    }

}

package cp.campus.campusTechHub.repository;

import cp.campus.campusTechHub.entity.WorkshopResource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopResourceRepository extends JpaRepository<WorkshopResource, Long>  {

    List<WorkshopResource> findByWorkshopId(Long workshopId);

}

package cp.campus.campusTechHub.repository;

import cp.campus.campusTechHub.entity.Enrollment;
import cp.campus.campusTechHub.entity.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    //save()
    //findById()
    //findAll()

    boolean existsByUserIdAndWorkshopIdAndStatus(Long userId, Long workshopId, EnrollmentStatus status);

    Long countByWorkshopIdAndStatus(Long workshopId, EnrollmentStatus status);

    List<Enrollment> findByUserId(Long userId);

    List<Enrollment> findByWorkshopIdAndStatus(Long workshopId, EnrollmentStatus status);

    Optional<Enrollment> findByUserIdAndWorkshopIdAndStatus(Long userId, Long workshopId, EnrollmentStatus status);
}

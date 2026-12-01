package cp.campus.campusTechHub.repository;

import cp.campus.campusTechHub.entity.Rol;
import cp.campus.campusTechHub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);

    boolean existsByRol(Rol rol);

    Optional<User> findByEmail(String email);

}

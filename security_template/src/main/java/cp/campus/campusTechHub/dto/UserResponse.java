package cp.campus.campusTechHub.dto;

import cp.campus.campusTechHub.entity.Rol;

public record UserResponse(Long id, String name, String email, Rol rol) {
}

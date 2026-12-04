package cp.campus.campusTechHub.dto;

public record TokenResponse(
        String token,
        String tokenType,
        long expiresIn
) {
}

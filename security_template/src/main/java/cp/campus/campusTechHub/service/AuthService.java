package cp.campus.campusTechHub.service;

import cp.campus.campusTechHub.dto.LoginRequest;
import cp.campus.campusTechHub.dto.TokenResponse;
import cp.campus.campusTechHub.entity.User;
import cp.campus.campusTechHub.repository.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final String dummyPasswordHash;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, String dummyPasswordHash) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.dummyPasswordHash = passwordEncoder.encode("Clave-simulada-para-comparacion");
    }

    public TokenResponse login(LoginRequest request) {
        String email = request.email().strip().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(email).orElse(null);

        String hash = user == null
                ? dummyPasswordHash
                : user.getPasswordHash();

        boolean passwordMatches = passwordEncoder.matches(
                request.password(), hash);

        if (user == null || !passwordMatches) {
            throw new BadCredentialsException("Credenciales inválidas");
        }

        return jwtService.generateToken(user);
    }
}

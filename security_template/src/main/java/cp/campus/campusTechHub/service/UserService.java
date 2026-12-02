package cp.campus.campusTechHub.service;

import cp.campus.campusTechHub.dto.UserRequest;
import cp.campus.campusTechHub.dto.UserResponse;
import cp.campus.campusTechHub.entity.User;
import cp.campus.campusTechHub.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService( UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse create(UserRequest request){
        String email=request.email().strip().toLowerCase();
        if (userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("A user with --" + email + "-- already exists");
        }
        User user = new User();
        user.setName(request.name().strip());
        user.setEmail(email);
        user.setRole(request.role());
        user.setPassword(passwordEncoder.encode(request.password()));
        User saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole());
    }

    //@Transactional
    //public UserResponse findAll(UserRequest request){

    //}
}

package cp.campus.campusTechHub.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                                .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/workshops").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/workshops/*").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PATCH, "/api/workshops/*/status").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.GET, "/api/workshops/*/enrollments").hasRole("ADMIN")
                                .requestMatchers("/api/users", "/api/users/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/workshops/*/enroll").hasRole("USER")
                                .requestMatchers(HttpMethod.DELETE, "/api/workshops/*/enroll").hasRole("USER")
                                .requestMatchers(HttpMethod.GET,"/api/enrollments/my").hasRole("USER")
                                .requestMatchers(HttpMethod.GET, "/api/workshops", "/api/workshops/*").hasAnyRole("ADMIN", "USER")
                                .anyRequest().authenticated()

                        );


        return http.build();
    }





}

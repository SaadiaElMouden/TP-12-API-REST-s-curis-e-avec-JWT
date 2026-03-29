package ma.fst.security.spring_jwt_api.config;

import ma.fst.security.spring_jwt_api.entities.Role;
import ma.fst.security.spring_jwt_api.entities.User;
import ma.fst.security.spring_jwt_api.repositories.RoleRepository;
import ma.fst.security.spring_jwt_api.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {

            if (userRepo.findByUsername("admin").isEmpty()) {

                Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
                Role userRole = roleRepo.save(new Role(null, "ROLE_USER"));

                User admin = new User(null, "admin", encoder.encode("1234"), true, List.of(adminRole, userRole));
                User user = new User(null, "user", encoder.encode("1111"), true, List.of(userRole));

                userRepo.saveAll(List.of(admin, user));
            }
        };
    }
}
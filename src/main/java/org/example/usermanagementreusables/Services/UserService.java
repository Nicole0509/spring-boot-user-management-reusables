package org.example.usermanagementreusables.Services;

import org.example.usermanagementreusables.Models.User;
import org.example.usermanagementreusables.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private final UserRepository userRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserService(UserRepository userRepository) {
        this.userRepo = userRepository;
    }

    public User register(User user) {

        if(userRepo.existsByEmail(user.getEmail())) {
            System.out.println("User already exists");
            return null;
        } else {
            user.setPasswordHarsh(encoder.encode(user.getPasswordHarsh()));
            return userRepo.save(user);
        }

    }

    public String verify(User user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        user.getPasswordHarsh()
                )
        );

        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(user.getEmail());
        }

        return null;
    }
}

package org.example.usermanagementreusables.Services;

import org.example.usermanagementreusables.Models.User;
import org.example.usermanagementreusables.Models.UserPrincipal;
import org.example.usermanagementreusables.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByEmail((username));

        if(user == null){
            throw new UsernameNotFoundException(username);
        } else {
            return new UserPrincipal(user);
        }
    }
}

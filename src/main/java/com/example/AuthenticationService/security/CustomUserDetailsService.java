package com.example.AuthenticationService.security;

import com.example.AuthenticationService.model.User;
import com.example.AuthenticationService.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserDetailsService(UserRepository _userRepository) {
        this.userRepository = _userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
           User user=userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
           return new CustomUserDetails(user);
    }
}

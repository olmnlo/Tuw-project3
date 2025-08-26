package org.example.sambank.Service;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Api.ApiException;
import org.example.sambank.Model.User;
import org.example.sambank.Repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OurUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findUserByUsername(username);
        if (user == null){
            throw new ApiException("wrong username or password");
        }
        return user;
    }
}

package studentdemo.student.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import studentdemo.student.model.Userr;
import studentdemo.student.repository.UserRepo;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepo userRepo;

    public CustomUserDetailsService(
            UserRepo userRepo){

        this.userRepo = userRepo;
    }

    @Override
    public UserDetails
    loadUserByUsername(
            String username)

            throws UsernameNotFoundException {

        Userr user =

                userRepo
                        .findByUsername(username)

                        .orElseThrow(

                                () ->

                                        new UsernameNotFoundException(
                                                "User not found"
                                        )
                        );

        return User.builder()

                .username(
                        user.getUsername()
                )

                .password(
                        user.getPassword()
                )

                .roles(
                        user.getRole()
                )

                .build();
    }
}
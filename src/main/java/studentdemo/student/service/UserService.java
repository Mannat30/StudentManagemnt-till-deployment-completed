package studentdemo.student.service;

import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import studentdemo.student.model.Userr;

import studentdemo.student.repository.UserRepo;
@Service
public class UserService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepo userRepo,
            PasswordEncoder passwordEncoder){

        this.userRepo=userRepo;
        this.passwordEncoder=passwordEncoder;
    }

    public Userr save(Userr user){

        user.setPassword(

                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        return userRepo.save(user);
    }
}
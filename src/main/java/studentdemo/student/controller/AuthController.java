package studentdemo.student.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import studentdemo.student.dto.LoginRequest;
import studentdemo.student.model.Userr;
import studentdemo.student.service.JwtService;
import studentdemo.student.service.UserService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    private final AuthenticationManager authManager;

    private final JwtService jwtService;

    public AuthController(

            UserService userService,

            AuthenticationManager authManager,

            JwtService jwtService){

        this.userService = userService;

        this.authManager = authManager;

        this.jwtService = jwtService;
    }


    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<Userr>
    register(

            @RequestBody Userr user){

        Userr savedUser =

                userService.save(user);

        return ResponseEntity

                .status(
                        HttpStatus.CREATED
                )

                .body(savedUser);
    }


    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<String>
    login(

            @RequestBody LoginRequest request){

        authManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getUsername(),

                        request.getPassword()
                )
        );

        String token =

                jwtService.generateToken(

                        request.getUsername()
                );

        return ResponseEntity.ok(
                token
        );
    }
}
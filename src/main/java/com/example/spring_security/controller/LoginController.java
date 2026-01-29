package com.example.spring_security.controller;


import com.example.spring_security.model.User;
import com.example.spring_security.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin
public class LoginController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepos;


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        ResponseEntity response=null;
        try{
            String hashPassword=passwordEncoder.encode(user.getPassword());
            user.setPassword(hashPassword);
            User saveUser=userRepos.save(user);
            if(saveUser.getId()>0){
                response=ResponseEntity.status(HttpStatus.CREATED)
                        .body("User registered successfully");
            }
        } catch (Exception ex) {
        response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)  // Changed!
                .body("An exception occurred: " + ex.getMessage());
    }
        return response;
    }
}

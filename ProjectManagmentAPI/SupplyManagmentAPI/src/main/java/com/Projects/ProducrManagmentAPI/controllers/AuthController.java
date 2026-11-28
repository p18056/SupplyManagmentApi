package com.Projects.ProducrManagmentAPI.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Projects.ProducrManagmentAPI.models.User;
import com.Projects.ProducrManagmentAPI.reposetory.UserRepo;
import com.Projects.ProducrManagmentAPI.services.AuthService;
import com.Projects.ProducrManagmentAPI.services.UserService;

@RestController 
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;
    private UserService userService;

    public AuthController(AuthService authService, UserService userService)
    {
        this.authService = authService;
        this.userService = userService;
    }
    {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping ("register/{email}/{username}/{age}/{password}/{repeatpassword}")
    public ResponseEntity<String> Register(@PathVariable("email") String email,@PathVariable("username") String username, @PathVariable("age") int age, @PathVariable("password") String password, @PathVariable("repeatpassword") String repeatPassword )
    {
        User user =  userService.getUser(email);
        if( user != null) return new ResponseEntity<String>("User already exists", HttpStatus.BAD_REQUEST);
        else if(!password.equals(repeatPassword)) return new ResponseEntity<String>("Passwords do not match", HttpStatus.FORBIDDEN);
        else{
            try{
                User user1 = new User();
                user1.setEmail(email);
                user1.setUsername(username);
                user1.setAge(age);
                user1.setRole("User");
                user1.setHashedPasswordFromPassword(password);
                userService.addUser(user1);
                return new ResponseEntity<String>("User created successfully", HttpStatus.CREATED);
            }
            catch(Exception e)
            {
                return new ResponseEntity<String>("Error creating user", HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
    }

    @PostMapping("login/{email}/{password}")
    public ResponseEntity<String> Login(@PathVariable("email") String email,@PathVariable("password") String password)
    {
        User user =  userService.getUser(email);
        if(user == null) return new ResponseEntity<String>("Email or password is incorrect", HttpStatus.NOT_FOUND);
        else if(user.verifyPassword(password)) return new ResponseEntity<String>(authService.createUserToken(user), HttpStatus.OK);
        else return new ResponseEntity<String>("Email or password is incorrect", HttpStatus.NOT_FOUND);
    }

}

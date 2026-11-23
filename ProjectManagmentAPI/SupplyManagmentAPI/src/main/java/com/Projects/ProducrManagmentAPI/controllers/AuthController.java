package com.Projects.ProducrManagmentAPI.controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Projects.ProducrManagmentAPI.models.User;
import com.Projects.ProducrManagmentAPI.reposetory.UserRepo;

@RestController 
public class AuthController {

    @PostMapping ("register/{email}/{username}/{age}/{password}/{repeatpassword}")
    public void Register(@PathVariable("email") String email,@PathVariable("username") String username, @PathVariable("age") int age, @PathVariable("password") String password, @PathVariable("repeatpassword") String repeatPassword )
    {
        UserRepo repo =  new UserRepo();
        User user =  repo.getUser(email);
        if( user != null) return;
        else if(!password.equals(repeatPassword)) return;
        else{
            try{
                User user1 = new User();
                user.setEmail(email);
                user.setUsername(username);
                user.setAge(age);
                user.setRole("User");
                user.setHashedPasswordFromPassword(password);
                repo.addUser(user1);
            }
            catch(Exception e)
            {

            }
        }
    }

    @PostMapping("login/{email}/{password}")
    public String Login(@PathVariable("email") String email,@PathVariable("password") String password)
    {
        UserRepo repo =  new UserRepo();
        User user =  repo.getUser(email);
        if(user == null) return "";
        else if(user.verifyPassword(password)) return createUserToken(user);
        else return "";
    }

    private String createUserToken(User user)
    {
        return "user has logged in successfully";
    }
}

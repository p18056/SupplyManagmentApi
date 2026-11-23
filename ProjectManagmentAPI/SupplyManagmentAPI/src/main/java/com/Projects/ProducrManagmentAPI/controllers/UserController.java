package com.Projects.ProducrManagmentAPI.controllers;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.SelectionQuery;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Projects.ProducrManagmentAPI.DtoObjects.UserDto;
import com.Projects.ProducrManagmentAPI.models.Product;
import com.Projects.ProducrManagmentAPI.models.User;
import com.Projects.ProducrManagmentAPI.reposetory.UserRepo;

@RestController 
public class UserController {

    @GetMapping("/users")
    public List<UserDto> getAllUsers()
    {   
        UserRepo repo = new UserRepo();
        List<User> users = repo.getUsers();
        List<UserDto> userDtos = new ArrayList<UserDto>();
        for(User user: users)
        {
            userDtos.add(new UserDto(user));
        }
        return userDtos;
    }

    @GetMapping("/users/{email}")
    public UserDto getUser(@PathVariable String email)
    {   
        UserRepo repo = new UserRepo();
        return  new UserDto(repo.getUser(email));

    }

    @PostMapping("createuser")
    public void createUser(User user)
    {   
        UserRepo repo = new UserRepo();
        repo.addUser(user);

    }

    @PostMapping("updateuser")
    public void updateUser(User user)
    {   
        UserRepo repo = new UserRepo();
        repo.updateUser(user);

    }

    @PostMapping("deleteuser")
    public void deleteUser(String email)
    {
        UserRepo repo = new UserRepo();
        User user = repo.getUser(email);
        repo.DeleteUser(user);
    }
    
}

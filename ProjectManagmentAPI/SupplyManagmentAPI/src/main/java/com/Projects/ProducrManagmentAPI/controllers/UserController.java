package com.Projects.ProducrManagmentAPI.controllers;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.Projects.ProducrManagmentAPI.services.UserService;

@RestController 
@RequestMapping("/users")
public class UserController {

    @GetMapping("/getusers")
    public List<UserDto> getAllUsers()
    {   
        UserService service = new UserService();
        return service.getAllUsers();
    }

    @GetMapping("/getusers/{email}")
    public UserDto getUser(@PathVariable String email)
    {   
        UserService service =  new UserService();
        return  new UserDto(service.getUser(email));

    }

    @PostMapping("createuser")
    public void createUser(User user)
    {   
        UserService service =  new UserService();
        service.addUser(user);

    }

    @PostMapping("updateuser")
    public void updateUser(User user)
    {   
        UserService service =  new UserService();
        service.updateUser(user);

    }

    @PostMapping("deleteuser")
    public void deleteUser(String email)
    {
        UserService service =  new UserService();
        service.deleteUser(email);
    }
    
}

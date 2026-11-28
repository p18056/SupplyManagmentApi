package com.Projects.ProducrManagmentAPI.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Projects.ProducrManagmentAPI.DtoObjects.UserDto;
import com.Projects.ProducrManagmentAPI.models.User;
import com.Projects.ProducrManagmentAPI.reposetory.UserRepo;

@Service 
public class UserService {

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

    public User getUser(String email)
    {   
        UserRepo repo = new UserRepo();
        return  repo.getUser(email);

    }

    public void addUser(User user)
    {   
        UserRepo repo = new UserRepo();
        repo.addUser(user);

    }

    public void updateUser(User user)
    {   
        UserRepo repo = new UserRepo();
        repo.updateUser(user);

    }

    public void deleteUser(String email)
    {   
        UserRepo repo = new UserRepo();
        User user = repo.getUser(email);
        repo.DeleteUser(user);
    }


    
}

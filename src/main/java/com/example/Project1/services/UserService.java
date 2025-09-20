package com.example.Project1.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Project1.models.User;
import com.example.Project1.repository.Repo;

@Service
public class UserService {

    @Autowired
    private Repo repo;

    public User saveUser(User user){
        return repo.save(user);
    }

    public List<User> getAllUsers(){
        return repo.findAll();
    }

    public Optional<Object> updateUser(Long id,User user1){
        return repo.findById(id).map(user2 ->{
            user2.setName(user1.getName());
            user2.setEmail(user1.getEmail());
            return repo.save(user2);
        });
    }

    public String deleteUser(Long id){
        repo.deleteById(id);
        return "deleted Successfully";
    }
}

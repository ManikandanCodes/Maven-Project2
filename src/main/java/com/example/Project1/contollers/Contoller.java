package com.example.Project1.contollers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Project1.models.User;
import com.example.Project1.services.UserService;


@RestController
public class Contoller {

@Autowired
private UserService us;
@GetMapping("/get/users")
public List<User> getUsers(){
    return us.getAllUsers();
}

@PostMapping("/add/user")
public User addUser(@RequestBody User user){
    return us.saveUser(user);
}

@PutMapping("update/user/{id}")
    public Optional<Object> updateUser(@PathVariable Long id, @RequestBody User user){
        return us.updateUser(id,user);
}

@DeleteMapping("/delete/user/{id}")
    public String deleteUser(@PathVariable Long id){
        us.deleteUser(id);
        return "Deleted Successfully";
    }
}

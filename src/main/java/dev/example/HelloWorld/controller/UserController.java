package dev.example.HelloWorld.controller;

import dev.example.HelloWorld.Entity.UserEntity;

import dev.example.HelloWorld.Exeception.ExeceptionWithError;
import dev.example.HelloWorld.Models.User;
import dev.example.HelloWorld.Repositary.repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private repository repository;
    @GetMapping("/ragul")
    public List<UserEntity> userControl(){
   //   return Arrays.asList(new User("ragul", 1L, "ragul@gmail.com"));
          return repository.findAll();
    }
    @PostMapping("/ragul")
    public UserEntity createUser(@RequestBody UserEntity user){
      return  repository.save(user);

    }
    @GetMapping("/ragul/{id}")
    public UserEntity getUserByid(@PathVariable Long id){
        return repository.findById(id).orElseThrow(()-> new ExeceptionWithError("user not found with this id"+id));
    }
    @PutMapping("/ragul/{id}")
    public UserEntity updateUser(@RequestBody UserEntity user ,@PathVariable Long id){
       UserEntity user1 = repository.findById(id).orElseThrow(()-> new ExeceptionWithError("user not found with this id"+id));
       user1.setEmail(user.getEmail());
       user1.setName(user.getName());
      return repository.save(user1);
    }
    @DeleteMapping("/ragul/{id}")
    public ResponseEntity<?> DeleteUser(@PathVariable Long id){
        UserEntity user1 = repository.findById(id).orElseThrow(()-> new ExeceptionWithError("user not found with this id"+id));
        repository.delete(user1);
        return ResponseEntity.ok().build();
    }

}

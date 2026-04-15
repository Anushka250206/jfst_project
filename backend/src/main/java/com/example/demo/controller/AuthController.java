
package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 @Autowired UserRepository repo;

 @PostMapping("/register")
 public User register(@RequestBody User u){ return repo.save(u); }

 @PostMapping("/login")
 public String login(@RequestBody User u){
  User user=repo.findByEmail(u.getEmail());
  if(user!=null && user.getPassword().equals(u.getPassword())){
   return new JwtUtil().generateToken(user.getEmail());
  }
  return "Invalid";
 }
}

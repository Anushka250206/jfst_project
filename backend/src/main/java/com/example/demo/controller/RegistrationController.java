
package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.model.Registration;
import com.example.demo.repository.RegistrationRepository;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {
 @Autowired RegistrationRepository repo;

 @PostMapping
 public Registration register(@RequestBody Registration r){ return repo.save(r); }

 @GetMapping
 public List<Registration> getAll(){ return repo.findAll(); }
}

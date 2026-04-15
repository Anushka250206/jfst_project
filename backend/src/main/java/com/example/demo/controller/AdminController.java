
package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.repository.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
 @Autowired UserRepository u;
 @Autowired EventRepository e;
 @Autowired RegistrationRepository r;

 @GetMapping("/stats")
 public Map<String,Long> stats(){
  Map<String,Long> m=new HashMap<>();
  m.put("users",u.count());
  m.put("events",e.count());
  m.put("registrations",r.count());
  return m;
 }
}

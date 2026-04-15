
package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.model.Event;
import com.example.demo.repository.EventRepository;

@RestController
@RequestMapping("/api/events")
public class EventController {
 @Autowired EventRepository repo;

 @GetMapping
 public List<Event> getAll(){ return repo.findAll(); }

 @PostMapping
 public Event create(@RequestBody Event e){ return repo.save(e); }
}

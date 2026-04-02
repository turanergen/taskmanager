package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    TaskRepository repo;

    @GetMapping
    public List<Task> getAll() { return repo.findAll(); }

    @PostMapping
    public Task create(@RequestBody Task t) { return repo.save(t); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}

package com.example.restApi;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() throws Exception {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable int id) throws Exception {
        return service.getById(id);
    }

    @PostMapping
    public void create(@RequestBody Student student) throws Exception {
        service.create(student);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Student student) throws Exception {
        service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) throws Exception {
        service.delete(id);
    }
}
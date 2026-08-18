package com.palle.SpringJdbc.controller;

import com.palle.SpringJdbc.model.Student;
import com.palle.SpringJdbc.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@Slf4j
public class StudentController {
    @Autowired
    private StudentService service;

    @PostMapping("/insert")
    public void insert(@RequestBody Student s) {
        service.save(s);

    }

    @GetMapping("/getAll")
    public List<Student> get() {
        List<Student> students = service.get();
        log.info("students : {}", students);
        return students;
    }

    @PutMapping("/update/{id}")
    public Student update(@RequestBody Student s, @PathVariable int id) {
        service.update(s, id);
        log.info("student : {}", s);
        return s;

    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);

    }

    @GetMapping("/getOne/{id}")
    public Student getOne(@PathVariable int id) {
        Student s = service.getOne(id);
        log.info("Student Details s: {}", s);
        return s;

    }
}

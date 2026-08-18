package com.palle.SpringJdbc.service;

import com.palle.SpringJdbc.model.Student;
import com.palle.SpringJdbc.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public void save(Student s) {
        repo.saveAll(s);
    }

    public List<Student> get() {
        List<Student> all = repo.findAll();
        return all;


    }

    public Student update(Student s, int id) {
        repo.update(s, id);
        return s;
    }

    public void delete(int id) {
        repo.delete(id);
    }

    public Student getOne(int id) {
        return repo.getOne(id);

    }
}

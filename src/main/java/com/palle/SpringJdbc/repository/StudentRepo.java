package com.palle.SpringJdbc.repository;

import com.palle.SpringJdbc.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@Slf4j
public class StudentRepo {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void saveAll(Student s) {
        String sql = "insert into student(rollno, name, marks) values(?,?,?)";
        int effected = jdbcTemplate.update(sql, s.getRollno(), s.getName(), s.getMarks());
        System.out.println("no of rows " + effected);

    }

    public List<Student> findAll() {
        String sql = "select * from student";

        RowMapper<Student> mapper = (rs, rowNum) -> {
            Student s = new Student();
            s.setRollno(rs.getInt("rollno"));
            s.setName(rs.getString("name"));
            s.setMarks(rs.getDouble("marks"));
            return s;
        };

        return jdbcTemplate.query(sql, mapper);

    }

    public Student update(Student s, int id) {
        String sql = "update student set name=?, marks=? where rollno=?";
        int rows = jdbcTemplate.update(sql, s.getName(), s.getMarks(), id);
        if (rows > 0) {
            log.info("Updated Successfully");
        } else {
            log.info("Student details not found");
        }
        return s;

    }

    public void delete(int id) {
        String sql = "delete from student where rollno =?";
        int row = jdbcTemplate.update(sql, id);
        if (row > 0) {
            log.info("Student details deleted which rollno is  id :{} ", id);
        } else {
            log.info("did not find Student details with id :{} ", id);
        }

    }


    public Student getOne(int id) {
        String sql = "Select * from student where rollno =?";
        Student student = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Student.class), id);
        return student;
    }
}

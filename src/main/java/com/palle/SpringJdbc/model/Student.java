package com.palle.SpringJdbc.model;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Student {
    private int rollno;
    private String name;
    private double marks;
}

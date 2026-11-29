package com.example.practice;
import java.util.List;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Value;

@RestController 
public class CourseController {

    record Course (int id, String name, String duration, double fee){}
    
    @GetMapping("/course")
    public Course Courses()
    {
        return new Course(11, "Java","1 month" , 1000);
    }

    @GetMapping("/cources")
    public List <Course> sylab()
    {
        
        return List.of(
            new Course(1, "java", "1m", 1110),
            new Course(2, "spring", "2m", 990)

        );
    }

    @Value("${app.college-name}")
    private String college;

    @Value("${app.student-count}")
    private int student;

    @GetMapping("/info")
    public String Info()
    {
        return "college :"+college+ " Student count :"+student;
    }

}

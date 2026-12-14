package com.example.practice;
import java.util.Map;
import java.util.List;
import com.example.Entity.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@RestController 
@CrossOrigin(origins = {"http://localhost:8080", "http://localhost:5173"})
public class StudentController {
    
    @PostMapping("/student/new")
    public String postNewStudent(@RequestBody Map<String,Object> payload){
        System.out.println("Test 1 Recived----------------------------------");
        String status = App.saveStudent(payload);
        System.out.println("Test 5 Recived----------------------------------");
        return status;
        
    }

    @GetMapping("/student")
    public List<Student> getStudent()
    {
        System.out.println("Test 1 Recived----------------------------------");
        return App.getStudentInfo();
    }

    @PutMapping("/student/update")
}

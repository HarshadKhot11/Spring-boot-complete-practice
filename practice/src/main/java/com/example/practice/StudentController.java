package com.example.practice;
import java.util.Map;
import java.util.List;
import com.example.Entity.*;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;


@RestController 
@CrossOrigin(origins = {"http://localhost:8080", "http://localhost:5173"})
public class StudentController {
    
    @PostMapping("/student/new")
    public String postNewStudent(@Valid @RequestBody Student student){
        System.out.println("Test 1 Recived----------------------------------");
        String status = App.saveStudent(student);
        System.out.println("Test 5 Recived----------------------------------");
        return status;
        
    }

    @GetMapping("/student")
    public List<Student> getStudent()
    {
        System.out.println("Test 1 Recived----------------------------------");
        return App.getStudentInfo();
    }

     @PutMapping("/student/update/{id}")
    public String putStudent(@PathVariable Long id)
    {
        System.out.println("test 6 ------------------update practice");
        return App.putStudentInfo(id);
    }

     @DeleteMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable Long id)
    {
        System.out.println("test 7 --------------delete student");
        return App.deleteStudentInfo(id);
    }
}

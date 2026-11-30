package com.example.practice;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:8080", "http://localhost:5173"})
public class HelloController {

    @GetMapping("/hello")
    public String Hello()
    {
        return "This is hello funciton run using spring boot get mapping and rest controller";
    }

    @PostMapping("/new/blog")
    public String NewBlog(@RequestBody Map<String,Object> paylod)
    {
        System.out.println(paylod);
        return "blog info is received";

    }
    
}

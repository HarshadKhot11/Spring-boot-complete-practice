package com.example.Entity;
import jakarta.persistence.*;
//import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Email;

@Entity
@Table(name = "student") 
public class Student {
    

    
    @Id                                   // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // MySQL AUTO_INCREMENT
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min=2, max=40, message = "Name must be 2 to 40 character")
    @Column(nullable = false, length = 60)
    private String name;

    @Email(message = "email is not sutaible")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Min(value = 35, message = "This form is only for passed students")
    private Integer marks;                // no annotation: column "marks" is created anyway

    protected Student() { }               // required by Hibernate

    public Student(String name, String email, Integer marks) {
        this.name = name; this.email = email; this.marks = marks;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public Integer getMarks() { return marks; }
    public void setMarks(Integer marks) { this.marks = marks; }

    @Override
    public String toString() { return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}"; }
}

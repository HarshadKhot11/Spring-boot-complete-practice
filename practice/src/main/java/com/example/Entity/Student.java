package com.example.Entity;

import jakarta.persistence.*;

@Entity 
@Table(name = "student")
public class Student {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length=60)
    private String name;

    @Column(nullable = false, length=100, unique = true)
    private String email;

    private Integer marks;

    private Student(){};

    public Student(long id, String name, String email,int marks)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.marks = marks;
    }

    public long getId()
    {
        return id;
    }
    public void setId(long id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getEmail()
    {
        return email;
    }
    public void setEmail(String email)
    {
        this.email= email;
    }

    public Integer getMarks()
    {
        return marks;
    }
    public void setMarks(Integer marks)
    {
        this.marks = marks;
    }

    @Override
    public String toString()
    {
        return "Student{ Id :"+id+ " Name :"+name+ " Email :"+email+ " Marks :"+marks+ "}";
    }
}

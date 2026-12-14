package com.example.Entity;

// import jakarta.persistence.*;

// @Entity 
// @Table(name = "student")
// public class Student {
    
//     @Id 
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     @Column(name = "id")
//     private long id;

//     @Column(nullable = false, length=60)
//     private String name;

//     @Column(nullable = false, length=100, unique = true)
//     private String email;

//     private Integer marks;

//     protected Student(){};

//     public Student(String name, String email,Integer marks)
//     {
//         this.name = name;
//         this.email = email;
//         this.marks = marks;
//     }

//     public long getId()
//     {
//         return id;
//     }
//     // public void setId(long id)
//     // {
//     //     this.id = id;
//     // }

//     public String getName()
//     {
//         return name;
//     }
//     public void setName(String name)
//     {
//         this.name = name;
//     }

//     public String getEmail()
//     {
//         return email;
//     }
//     public void setEmail(String email)
//     {
//         this.email= email;
//     }

//     public Integer getMarks()
//     {
//         return marks;
//     }
//     public void setMarks(Integer marks)
//     {
//         this.marks = marks;
//     }

//     @Override
//     public String toString()
//     {
//         return "Student{ Id :"+id+ " Name :"+name+ " Email :"+email+ " Marks :"+marks+ "}";
//     }
// }

import jakarta.persistence.*;


@Entity
@Table(name = "student") 
public class Student {
    

    
    @Id                                   // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // MySQL AUTO_INCREMENT
    private Long id;

    @Column(nullable = false, length = 60)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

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

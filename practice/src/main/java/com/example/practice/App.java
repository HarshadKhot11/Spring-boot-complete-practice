package com.example.practice;

import java.util.*;

import com.example.util.HibernateUtil;
import com.example.Entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {
    public static String saveStudent(Student student)
    {
        try(Session session = HibernateUtil.getSessionFactory().openSession())
        {
            Transaction tx = session.beginTransaction();
            
            // String name = (String) payload.get("name");
            // String email = (String) payload.get("email");
            // Integer marks = (Integer) payload.get("marks");
            // System.out.println("Test 2 Recived----------------------------------"+name+email+marks);
            // Student s1 = new Student(name,email,marks);
            // System.out.println("Test 3 Recived----------------------------------"+s1);
            // session.persist(s1);

            session.persist(student);

            tx.commit();

        }

        return "data added successfully";
    }


    public static List<Student> getStudentInfo()
    {
        try(Session session = HibernateUtil.getSessionFactory().openSession())
        {
            List<Student> students = session
            .createQuery("FROM Student",Student.class)
            .list();
            System.out.println("Test2----------------------------------------"+students);
            return students;

        }
    }

    public static String putStudentInfo(Long id)
    {
        try(Session session = HibernateUtil.getSessionFactory().openSession())
        {
            Transaction tx = session.beginTransaction();
            Student stud = session.get(Student.class,id);
            
            if(stud == null)
            {
                return "Student not found";
            }
            stud.setName("Vishal");

            tx.commit();
        }


        return "Student updated successfully...";
    }


    public static String deleteStudentInfo(Long id)
    {
        try(Session session = HibernateUtil.getSessionFactory().openSession())
        {
            Transaction tx = session.beginTransaction();
            Student student4 = session.get(Student.class,id);

            if(student4 == null)
            {
                return "student not found";
            }
            session.remove(student4);
            tx.commit();
        }
        return "Student deleted successfully";
    }
}

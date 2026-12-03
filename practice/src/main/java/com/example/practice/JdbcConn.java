package com.example.practice;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class JdbcConn {
    static final String URL = "jdbc:mysql://localhost:3306/school";
    static final String USER = "root";
    static final String PASS = "Harshad@11";

    public static void main(String args[]) throws SQLException
    {
        try(Connection con = DriverManager.getConnection(URL,USER,PASS)){
            System.out.println("database connection successfull");
        

        // try(Statement st = con.createStatement()){
        //     st.executeUpdate("""
        //         CREATE TABLE IF NOT EXISTS teacher(
        //             id INT PRIMARY KEY AUTO_INCREMENT ,
        //             name VARCHAR(50) NOT NULL,
        //             subject VARCHAR(50) NOT NULL,
        //             age INT NOT NULL  
        //     )          
        //     """);
        //     System.out.println("Table created successfuly");
        // }

        // String sql1 = "INSERT INTO teacher (id,name,subject,age) VALUES (?,?,?,?)";
        // try(PreparedStatement ps = con.prepareStatement(sql1)){
        //     Object[][] data = {
        //     {1,"Harshad","Java",24},
        //     {2,"Vishal","Angular",25},
        //     {3,"Chougle","Tally",25}
        //     };

        //     for(Object[] row : data){
        //         ps.setInt(1,(Integer)row[0]);
        //         ps.setString(2,(String)row[1]);
        //         ps.setString(3,(String)row[2]);
        //         ps.setInt(4,(Integer)row[3]);

        //         ps.executeUpdate();
        //     }
            
        //     System.out.println("data inserted succesfuly");
        // }


        // record Teacher (int id, String name, String subject, int age){};

        // String sql2 = "SELECT id,name,subject,age FROM teacher WHERE name = ?";
        // try(PreparedStatement ps = con.prepareStatement(sql2)){
        //     List<Teacher> list = new ArrayList<>();

        //     ps.setString(1,"Vishal");
        //     ResultSet rs = ps.executeQuery();

        //     while(rs.next())
        //     {
        //         list.add(new Teacher(rs.getInt("id"), rs.getString("name"), rs.getString("subject"), rs.getInt("age")));
        //     }

        //     list.forEach(s -> System.out.println(s));
        // }

        // String sql3 = "UPDATE teacher SET name = 'Swapnil' WHERE id = ?";
        // try (PreparedStatement ps = con.prepareStatement(sql3)){
        //     ps.setInt(1,3);
        //     System.out.println("Table updated as "+ ps.executeUpdate());

        // }

        // try(PreparedStatement sp = con.prepareStatement("DELETE FROM teacher WHERE id = ?")){
        //     sp.setInt(1,3);
        //     System.out.println("delete ? :"+sp.executeUpdate());
        // }

        try(PreparedStatement sp = con.prepareStatement("INSERT INTO teacher (id,name,subject,age) VALUES (?,?,?,?)")){
            Object[][] info = {
                {5,"Jadhav","History",25},
                {6,"Matrix","Maths",3},
                {7,"Redmi","Web",8}
            };

            for(Object[] items : info)
            {
                sp.setInt(1,(Integer) items[0]);
                sp.setString(2,(String) items[1]);
                sp.setString(3,(String) items[2]);
                sp.setInt(4,(Integer) items[3]);

                sp.executeUpdate();
                System.out.println("value added successfully");
            }
        }
        }
    }
}

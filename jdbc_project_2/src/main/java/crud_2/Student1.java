package crud_2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student1 {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/student1","root","root");
	  Statement s = c.createStatement();
//	  s.execute("create database student1");
//	  System.out.println("database created");
//	  s.execute("create table student_details(id int,name varchar(20))");
//	  System.out.println("table created");
//	  s.execute("insert into student_details values(102,'krishna')");
//	  s.execute("insert into student_details values(103,'rukku')");
//	  s.execute("insert into student_details values(103,'prashanth')");
//	  s.execute("insert into student_details values(104,'paddu')");
//	  System.out.println("values inseeted");
	  
//	  s.execute("delete from student_details where id=102");
//	  System.out.println("deleted");
	  
//	  s.execute("update student_details set name='macha' where id=104");
//	  System.out.println("updated");
//	  s.execute("truncate student_details");
//	  System.out.println("truncated");
	  
//	  s.execute("drop table student_details");
//	  System.out.println("dropped");
}
}

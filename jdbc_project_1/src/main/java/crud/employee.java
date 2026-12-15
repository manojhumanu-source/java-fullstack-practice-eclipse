package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class employee {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","root");
	Statement s =c.createStatement();
	//create table
//	s.execute("create database employee");
//	System.out.println("database created");
//	s.execute("create table emp_det(id int primary key,name varchar(50))");
//	System.out.println("table created");
	
	
	//insert values
//	
//s.execute("truncate table emp_det");
//	s.execute("create table emplo(id int primary key,name varchar(50))");
	//insert values
//	
//	s.execute("insert into emp_det values(101,'chinnu')");
//	s.execute("insert into emp_det values(102,'chidu')");
//	s.execute("insert into emp_det values(103,'amam')");
//	s.execute("insert into emp_det values(104,'kush')");
//	s.execute("insert into emp_det values(105,'krish')");
	
	s.execute("select * from emplo");
}
}

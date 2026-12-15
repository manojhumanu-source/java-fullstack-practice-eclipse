package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class crud {
public static void main(String[] args) throws SQLException, ClassNotFoundException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/","root","root");
	Statement s=c.createStatement();
//	s.execute("create database Employ");
//	System.out.println("db created");
	s.execute("create table empl_det id int primarykey,name varchar(20)");
	System.out.println("tb created");
}
}

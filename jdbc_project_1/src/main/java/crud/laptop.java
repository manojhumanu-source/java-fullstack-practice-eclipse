package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class laptop {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/store","root","root");
		Statement s =c.createStatement();
//		s.execute("create database store");
//		System.out.println("database created");
//		
//		s.execute("create table laptop(cost int,brand varchar(20)) ");
//		System.out.println("table created");
//		
//		s.execute("insert into laptop value(10000,'hp elitebook')");
//		s.execute("insert into laptop value(20000,'hp elite 789book')");
//		s.execute("insert into laptop value(30000,'hp g40')");
//		s.execute("insert into laptop value(40000,'hp elit')");
//		System.out.println("values entered");
		
//		s.execute("update laptop set brand='hpg409' where cost=10000");
//		System.out.println("updated");
		
//		s.execute("insert into laptop value(30909,'lg')");
//		System.out.println("inserted");
		
//		s.execute("delete from laptop where cost=10000");
//		System.out.println("deleted");
//		
		c.close();
		
	}
}

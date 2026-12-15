package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class school {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
		Statement s =c.createStatement();
//		s.execute("create database school");
//		System.out.println("db created");
		
//		s.execute("create table std_details(id int primary key,name varchar(20))");
//		System.out.println("tb created");
		
//		s.execute("insert into std_details values(102,'abc')");
//		s.execute("insert into std_details values(103,'def')");
//		s.execute("insert into std_details values(104,'papi')");
//		s.execute("insert into std_details values(105,'hyhy')");
//		System.out.println("inserted values");
		
//		s.execute("update std_details set name= 'harsha' where id =102");
//		System.out.println("updated");
		
//		s.execute("insert into std_details values(106,'rashid')");
//		System.out.println("inserted");
		
//		s.execute("delete from std_details where id =105");
//		System.out.println("deleted");
		c.close();
		
}
}
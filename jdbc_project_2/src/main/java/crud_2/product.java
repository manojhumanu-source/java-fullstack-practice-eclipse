package crud_2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class product {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	          Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/products1","root","root");
	          Statement s = c.createStatement();
//	          s.execute("create database products1");
//	          System.out.println("databse created");
	          
//	          s.execute("create table product_det(p_id int,p_name varchar(10))");
//	          System.out.println("table created");
//	          
	          Scanner sc= new Scanner(System.in);
//	          PreparedStatement ps1 = c.prepareStatement("insert into product_det values(?,?)");
//	          System.out.println("enter id");
//	          int id=sc.nextInt();
//	          ps1.setInt(1, id);
//	           String name=sc.next();
//	           ps1.setString(2, name);
//	           
//	           ps1.execute();
//	           System.out.println("values inserted");
	          
//	          PreparedStatement ps2 = c.prepareStatement("select * from product_det where p_id=?");
//	          
//	          System.out.println("enter id to fetch values");
//	          int id2=sc.nextInt();
//	          ps2.setInt(1, id2);
//	          
//	          ResultSet rs = ps2.executeQuery();
//	          rs.next();
//	          System.out.println(rs.getInt(1)+" "+rs.getString(2));
	          
//	          PreparedStatement ps3 = c.prepareStatement("delete from product_det where p_id=?");
//	          System.out.println("enter id to delete values");
//	          int id3=sc.nextInt();
//	          ps3.setInt(1, id3);
//	          ps3.execute();
//	          System.out.println("values deleted");
}
}

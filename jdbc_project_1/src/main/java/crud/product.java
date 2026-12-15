package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class product {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/product","root","root");
	Statement s =c.createStatement();
	//s.execute("create database product");
	//System.out.println("db created");
	//s.execute("create table prd_det(id int,prd_name varchar(10),qty int,price int,avilablty varchar(5))");
	//System.out.println("table created");
	
//	s.execute("insert into prd_det values(112,'gileete',10,200,'yes')");
//	s.execute("insert into prd_det values(113,'garnier',23,222,'no')");
//	s.execute("insert into prd_det values(114,'dishwasher',5,20000,'yes')");
//	
//	System.out.println("inserted");
//	
//	s.execute("delete from prd_det where id=112");
//	System.out.println("deleted");
//s.execute("delete from prd_det where id=113");
	//System.out.println("deleted");
	
//	s.execute("insert into prd_det values(114,'dishwasher',5,20000,'yes')");
//	s.execute("insert into prd_det values(113,'garnier',23,222,'no')");
//	System.out.println("inserted");
	//s.execute("insert into prd_det values(117,'tape',3,400,'yes')");
	//System.out.println("inserted");
	
//	s.execute("insert into prd_det values(121,'tub',33,4000,'yes')");
//	s.execute("insert into prd_det values(122,'tap',6,800,'yes')");
//	s.execute("insert into prd_det values(123,'gum',3,900,'no')");
//	s.execute("insert into prd_det values(124,'dairymilk',8,700,'yes')");
//	System.out.println("inserted");
	//s.execute("update prd_det set prd_name='lg fridge'where id=114");
	//System.out.println("updated");
	
//	s.execute("delete from prd_det where id=114");
//	System.out.println("deleted");
	ResultSet rs=s.executeQuery("select * from prd_det");
	while(rs.next()) {
		System.out.println("id= "+rs.getInt("id")+" prd_name= "+rs.getString("prd_name")+" qty= "+rs.getInt("qty")+" price= "+rs.getInt("price")+" avilablty= "+rs.getString("avilablty"));
        
	}
	rs.close();
	c.close();
}
	
}
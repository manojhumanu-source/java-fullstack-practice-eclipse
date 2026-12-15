package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Employee {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee1", "root", "root");
        Statement s=c.createStatement();
      //  s.execute("create database Employee1");
        //System.out.println("database created");

      // s.execute("create table em_detss(id int primary key,name varchar(50),phno bigint)");
        //System.out.println("table created");
        Scanner sc=new Scanner(System.in);
        //insert
//        
//        PreparedStatement ps1=c.prepareStatement("insert into em_detss values(?,?,?)");
//      System.out.println("Enter the ID");
//        int id1=sc.nextInt();
//        ps1.setInt(1, id1);
//        
//        System.out.println("Enter the name");
//        String name1=sc.next();
//        ps1.setString(2, name1);
//        
//        System.out.println("Enter the phone number");
//        long phno1=sc.nextLong();
//        ps1.setLong(3, phno1);
//       
//        ps1.execute();
//        System.out.println("values inserted");
        
        //update
        
//        PreparedStatement ps2=c.prepareStatement("update em_detss set name=?,phno=? where id=?");
//        System.out.println("Enter name need to update");
//        String name2=sc.next();
//        ps2.setString(1, name2);
//        
//        System.out.println("Enter the phone no to change");
//        long phno2=sc.nextLong();
//        ps2.setLong(2, phno2);
//        
//        System.out.println("Enter the id to change");
//        int id2=sc.nextInt();
//        ps2.setInt(3, id2);
//        
//        ps2.executeUpdate();
//        System.out.println("values updated");
        
        //fetch
        
 //       PreparedStatement ps3=c.prepareStatement("select * from em_detss where id=?");
   //     System.out.println("Enter id to fetch the values");
    //    int id3=sc.nextInt();
      //  ps3.setInt(1,id3);
        //ResultSet r=ps3.executeQuery();
       // r.next();
        //System.out.println(r.getInt(1)+ " "+ r.getString(2)+ " "+ r.getLong(3));
        
        //delete
        
       PreparedStatement ps4=c.prepareStatement("delete from em_detss where id=?");
        System.out.println("Enter id to delete");
        int id4=sc.nextInt();
        ps4.setInt(1, id4);
        ps4.execute();
        System.out.println("values are deleted");
	}

}
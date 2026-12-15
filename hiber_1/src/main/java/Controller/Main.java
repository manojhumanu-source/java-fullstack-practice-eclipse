package Controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	   EntityManager em  = emf.createEntityManager();
	  EntityTransaction et= em.getTransaction();
	  
//	  Student s1= new Student();
//	  s1.setStd_id(101);
//	  s1.setStd_name("chinnu");
//	  s1.setStd_sec('C');
//	  
//	  Student s2 =new Student();
//	  s2.setStd_id(102);
//	  s2.setStd_name("pappi");
//	  s2.setStd_sec('a');
//	  
//	  et.begin();
//	  em.persist(s1);
//	  em.persist(s2);
//	  et.commit();
//	  System.out.println("values inserted");
//	  Student s3=em.find(Student.class, 102);
//	  s3.setStd_name("ramuuu");
//	  
//	  et.begin();
//	  em.persist(s3);
//	  et.commit();
//	  System.out.println("values updated");
	  
	  
	  
	  //Student s4= em.find(Student.class,101);
	  //System.out.println(s4.getStd_id()+" "+s4.getStd_name()+" "+s4.getStd_sec());
	  
	  Student s5= em.find(Student.class,102);
	  et.begin();
	  em.remove(s5);
	  et.commit();
	  System.out.println("value removed successfully");
	  
}
}

package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class main {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	   EntityManager em  = emf.createEntityManager();
	  EntityTransaction et= em.getTransaction();
	  
	  person p1= new person();
	  p1.setP_id(101);
	  p1.setP_name("abc");
	  p1.setP_phno(907865321l);
	  
	  person p2 =new person();
	  p2.setP_id(102);
	  p2.setP_name("laksh");
	  p2.setP_phno(87378838l);
	  
	  pan pc1= new pan();
	  pc1.setPan_no("FGVC23433");
	  
	  pan pc2=new pan();
	  pc2.setPan_no("lopw243454");
	   
	  p1.setPc1(pc1);
	  p2.setPc1(pc2);
	  
	  pc1.setP1(p1);
	  pc2.setP1(p2);
	  
	  et.begin();
	  em.persist(p1);
	  em.persist(p2);
	  em.persist(pc1);
	  em.persist(pc2);
	  et.commit();
	  System.out.println("done");
	  
}
}

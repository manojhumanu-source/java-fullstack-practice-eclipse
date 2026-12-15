package controller_3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class main {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		   EntityManager em  = emf.createEntityManager();
		  EntityTransaction et= em.getTransaction();
		  
		  product p1=new product();
		  p1.setPr_id(191);
		  p1.setPr_name("mannn");
		  p1.setColor("red");
		  
		  
		  product p2 = new product();
		  p2.setPr_id(192);
		  p2.setPr_name("kriss");
		  p2.setColor("black");
		  
		  et.begin();
		  em.persist(p1);
		  em.persist(p2);
		  et.commit();
		  System.out.println("values inserted");
	}
}

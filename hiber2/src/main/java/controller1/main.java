package controller1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class main {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		   EntityManager em  = emf.createEntityManager();
		  EntityTransaction et= em.getTransaction();
		  
//		  Employee e1= new Employee();
//		  e1.setEmp_id(111);
//		  e1.setEmp_name("chins");
//		  e1.setEmp_sal(986677788);
//		  
//		  
//		  Employee e2= new Employee();
//		  e2.setEmp_id(112);
//		  e2.setEmp_name("kris");
//		  e2.setEmp_sal(986788990);
//		  et.begin();
//		  em.persist(e1);
//		  em.persist(e2);
//		  et.commit();
//		  System.out.println("values inserted");
		  
		  
		  
}
}
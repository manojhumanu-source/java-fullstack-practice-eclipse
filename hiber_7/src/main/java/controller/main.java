package controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class main {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		   EntityManager em  = emf.createEntityManager();
		  EntityTransaction et= em.getTransaction();
		  
		  student s1= new student();
		  s1.setStd_id(109);
		  s1.setStd_name("chins");
		  s1.setStd_sec('a');
		  
         student s2= new student();
         s2.setStd_id(102);
         s2.setStd_name("pings");
         s2.setStd_sec('a');
         
         
         student s3= new student();
         s3.setStd_id(104);
         s3.setStd_name("samps");
         s3.setStd_sec('d');
         
         courses c1=new courses();
         c1.setC_id(200);
         c1.setC_name("java full stack");
         
         courses c2= new courses();
         c2.setC_id(300);
         c2.setC_name("python full");
         
         courses c3= new courses();
         c3.setC_id(400);
         c3.setC_name("mern full");
         
         List<student> l1= new ArrayList();
         l1.add(s1);
         l1.add(s2);
         l1.add(s3);
         
         List<courses> l2 =new ArrayList();
         l2.add(c1);
         l2.add(c2);
         l2.add(c3);
         
         c1.setL1(l1);
         c2.setL1(l1);
         c3.setL1(l1);
         s1.setL2(l2);
         s2.setL2(l2);
         s3.setL2(l2);
         
         
         
         et.begin();
         em.persist(s1);
         em.persist(s2);
         em.persist(s3);
         em.persist(c1);
         em.persist(c2);
         em.persist(c3);
         et.commit();
         System.out.println("commistted");
         
         
}
}
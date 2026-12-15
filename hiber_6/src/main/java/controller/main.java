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
         
         
         
         trainer t1=new trainer();
         t1.setT_id(301);
         t1.setT_name("prajju");
         
         List<student> l1= new ArrayList();
         l1.add(s1);
         l1.add(s2);
         l1.add(s3);
         
         t1.setL1(l1);
         
         et.begin();
         em.persist(s1);
         em.persist(s2);
         em.persist(s3);
         em.persist(t1);
         
         et.commit();
         System.out.println("committedd");
         
}
}
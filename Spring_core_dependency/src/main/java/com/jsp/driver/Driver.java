package com.jsp.driver;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.jsp.components.Amul;
import com.jsp.components.Person;
import com.jsp.config.Myconfig;

public class Driver {
public static void main(String[] args) {
ApplicationContext ac	= new AnnotationConfigApplicationContext(Myconfig.class);
Person p = ac.getBean(Person.class);

//p.recharge();


//
//Amul a = ac.getBean(Amul.class);
//a.test();

}
}

package com.jsp.Driver;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.jsp.component.Employee;
import com.jsp.configuration.config;

public class Driver {
public static void main(String[] args) {
	ApplicationContext context=new AnnotationConfigApplicationContext(config.class);
	Employee bean = context.getBean(Employee.class);
	Employee bean2 = context.getBean(Employee.class);
	System.out.println(bean);
	System.out.println(bean2);
}
}

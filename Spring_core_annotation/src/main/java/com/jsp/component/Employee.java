package com.jsp.component;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Scope(value="prototype")
public class Employee {
	
	Employee(){
		System.out.println("employee constructor loaded");
	}

}

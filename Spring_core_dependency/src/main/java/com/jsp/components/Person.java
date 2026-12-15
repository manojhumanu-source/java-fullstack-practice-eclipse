package com.jsp.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component


public class Person {
//	@Autowired
private Mobile mobile;

public Person() {
	System.out.println("person connstructor loaded");
}

public Mobile getMobile() {
	return mobile;
}
//@Autowired
public void setMobile(Mobile mobile) {
	this.mobile = mobile;
}

Person(Mobile mobile){
	this.mobile=mobile;
	
}
public void recharge() {
	System.out.println("recharge mado ");
	getMobile().brand();
}
}

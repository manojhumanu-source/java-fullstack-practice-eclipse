package com.jsp.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Amul {

	@Autowired
	@Qualifier("butterScotch")
	Icecream cream;
	
	public void test() {
		cream.flavour();
	}
	
}

package com.jsp.components;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Chocolate implements Icecream{
	public void flavour() {
		System.out.println("chocolate icrecream fkavour");
	}

}

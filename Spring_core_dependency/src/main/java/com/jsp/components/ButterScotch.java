package com.jsp.components;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component

public class ButterScotch implements Icecream{
	public void flavour() {
		System.out.println("butterscotch flavour icecream");
	}

}

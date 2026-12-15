package arralists;

import java.util.ArrayList;

public class demo5 {
	public static void main(String[] args) {
		ArrayList l1= new ArrayList();
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(2.50);
		System.out.println("---------->"+l1);
		ArrayList l2= new ArrayList();
		l2.add(10);
		l2.add(20);
		l2.add("hello");
		l2.add(false);
		l2.add('A');
	System.out.println("l2---------->"+l2);
l1.removeAll(l2);
System.out.println(l1);
l1.retainAll(l2);
System.out.println(l1);
	}

}

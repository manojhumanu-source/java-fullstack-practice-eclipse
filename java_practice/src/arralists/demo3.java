package arralists;

import java.util.ArrayList;

public class demo3 {
public static void main(String[] args) {
	ArrayList l1= new ArrayList();
	l1.add(10);
	l1.add(10.5);
	l1.add("hello");
	l1.add(true);
	l1.add(2,50);
	System.out.println(l1);
	l1.remove(2);
	l1.remove(true);
	l1.set(2,"bye");
	System.out.println(l1);
}
}

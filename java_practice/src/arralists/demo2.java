package arralists;

import java.util.ArrayList;

public class demo2 {
	public static void main(String[] args) {
		ArrayList l1= new ArrayList();
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add(true);
		l1.add(2,50);
		System.out.println(l1);
	    System.out.println(l1.size());
	    System.out.println(l1.get(2));
	    System.out.println(l1.contains("hello"));
	    l1.clear();
	    System.out.println(l1.isEmpty());
		
		
	}
}

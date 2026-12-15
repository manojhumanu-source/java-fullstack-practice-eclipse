package Iteratorsss;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Sample22 {
	public static void main(String[] args) {
		List l1= new ArrayList();
		l1.add(90);
		l1.add(60.30);
		l1.add(true);
		l1.add("full");
		ListIterator itr= l1.listIterator();
		while(itr.hasNext()) {
			Object o1=itr.next();
			System.out.println(o1);	
		}
		
		while(itr.hasPrevious()) {
			Object o2=itr.previous();
			System.out.println(o2);
		}
	}
}

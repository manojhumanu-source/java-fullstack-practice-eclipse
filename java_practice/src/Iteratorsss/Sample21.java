package Iteratorsss;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class Sample21 {
	public static void main(String[] args) {
		List l1= new Vector();
		l1.add(1009);
		l1.add(20.09);
		l1.add(true);
		l1.add("jkiooo");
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

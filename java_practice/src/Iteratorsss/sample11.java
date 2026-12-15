package Iteratorsss;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class sample11 {
public static void main(String[] args) {
	LinkedHashSet l1=new LinkedHashSet();
	l1.add(1000);
	l1.add(20.122);
	l1.add('c');
	l1.add(true);
	l1.add("abc");
	Iterator itr=l1.iterator();
	while(itr.hasNext()) {
		Object o1=itr.next();
		System.out.println(o1);
	}
}
}

package Iteratorsss;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class sample12 {
public static void main(String[] args) {
	LinkedHashSet l1=new LinkedHashSet();
	l1.add(1.22);
	l1.add(20002);
	l1.add('h');
	l1.add(false);
	l1.add("abcdef");
	Iterator itr=l1.iterator();
	while(itr.hasNext()) {
		Object o1=itr.next();
		System.out.println(o1);
	}

}
}
